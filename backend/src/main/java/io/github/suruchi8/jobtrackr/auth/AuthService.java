package io.github.suruchi8.jobtrackr.auth;


import io.github.suruchi8.jobtrackr.common.ConflictException;
import io.github.suruchi8.jobtrackr.common.NotFoundException;
import io.github.suruchi8.jobtrackr.user.User;
import io.github.suruchi8.jobtrackr.user.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UserRepository users, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {

        String email = request.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("Email already exists");
        }

        String hash = passwordEncoder.encode(request.password());

        User saved = users.save(new User(email, hash, request.fullName()));

        return UserResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        User user = users.findByEmailIgnoreCase(request.email().trim())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        return tokenService.issue(user);
    }

    @Transactional(readOnly = true)
    public UserResponse me(Long userId) {
      return users.findById(userId)
              .map(UserResponse::from)
              .orElseThrow(() -> new NotFoundException("User not found"));
    }
}

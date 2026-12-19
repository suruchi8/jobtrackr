package io.github.suruchi8.jobtrackr.auth;


import io.github.suruchi8.jobtrackr.common.ConflictException;
import io.github.suruchi8.jobtrackr.user.User;
import io.github.suruchi8.jobtrackr.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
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
}

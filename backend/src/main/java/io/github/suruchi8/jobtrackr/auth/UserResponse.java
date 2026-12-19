package io.github.suruchi8.jobtrackr.auth;


import io.github.suruchi8.jobtrackr.user.User;

public record UserResponse(Long id, String email, String fullName)
{
    public static UserResponse from(User user)
    {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName()
        );
    }
}

package io.github.suruchi8.jobtrackr.auth;

import java.time.Instant;

public record AuthResponse(String token, Instant expiration, UserResponse user) {

}

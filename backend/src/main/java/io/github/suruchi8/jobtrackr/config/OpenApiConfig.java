package io.github.suruchi8.jobtrackr.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "JobTrackr API",
                version = "1.0",
                description = "Track your job applications"),
        security = @SecurityRequirement(name = "bearerAuth"))   // use the token on every endpoint
@SecurityScheme(
        name = "bearerAuth",                  // the name used above ☝️
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",                    // sends "Authorization: Bearer <token>"
        bearerFormat = "JWT")
public class OpenApiConfig {
}
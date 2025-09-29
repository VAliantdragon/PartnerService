package com.hdfclife.capstone.partner_service.partner_service.config; // Use your actual package name

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for OpenAPI (Swagger) documentation.
 * Defines the API metadata and the security scheme for JWT authentication.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Partner Service API",
                version = "1.0",
                description = "API for managing partner onboarding and data."
        ),
        // This applies the "bearerAuth" security scheme globally to all endpoints.
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT authentication token",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
    // This class is purely for annotation-based configuration.
    // No methods or fields are needed inside.
}
package com.aashrith.hospital_appointment_system.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI hospitalAppointmentOpenAPI() {

        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()

                .info(new Info()

                        .title("Hospital Appointment Scheduling System API")

                        .description("""
                                REST API for Hospital Appointment Scheduling System.

                                Features:
                                • Doctor Management
                                • Appointment Booking
                                • Slot Generation
                                • Appointment Lifecycle
                                • JWT Authentication
                                • Role Based Authorization
                                """)

                        .version("1.0.0")

                        .contact(new Contact()

                                .name("Aashrith")

                                .email("aashrith@example.com"))

                        .license(new License()

                                .name("Apache 2.0")

                                .url("https://www.apache.org/licenses/LICENSE-2.0"))

                )

                .externalDocs(new ExternalDocumentation()

                        .description("Project Documentation")

                        .url("https://github.com"))

                .addSecurityItem(
                        new SecurityRequirement().addList(securitySchemeName)
                )

                .components(
                        new Components()
                                .addSecuritySchemes(
                                        securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                );

    }

}
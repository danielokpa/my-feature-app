package com.example.todo.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI todoApi() {
        final String securitySchemeName = "ProductKeyAuth";

        return new OpenAPI()
            .info(new Info()
                .title("Todo API")
                .description("REST API for managing  Todo tasks")
                .version("1.0.0")
                .contact(new Contact()
                    .name("Daniel")
            )
            )
            .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name("x-product-key") // The actual header name
                                        .type(SecurityScheme.Type.APIKEY)
                                        .in(SecurityScheme.In.HEADER)
                                        .description("Provide your API access token in this field")));
    }
}

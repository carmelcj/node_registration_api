package com.stackly.node_registration_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Node Registration API")
                        .version("1.0.0")
                        .description("REST API to register and manage monitoring nodes")
                        .contact(new Contact()
                                .name("Stackly Team")
                                .email("support@stackly.com")));
    }
}
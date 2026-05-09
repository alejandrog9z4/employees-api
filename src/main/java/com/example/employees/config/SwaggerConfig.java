package com.example.employees.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI custoOpenAPI(){
        return  new OpenAPI()
                .info(
                        new Info()
                                .title("Employee API")
                                .description("Implementation of REST API in technical Challenge")
                                .version("1.0")
                                .contact(
                                        new Contact()
                                                .name("Alejandro Gudino Zamora")
                                                .email("g9z4alejandro@gmail.com")
                                                .url("https://github.com/alejandrog9z4/employee-api")
                                )
                );
    }
}

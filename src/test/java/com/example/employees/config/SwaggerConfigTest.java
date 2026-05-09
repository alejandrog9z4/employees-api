package com.example.employees.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SwaggerConfigTest {

    @Test
    void customOpenAPI_shouldExposeConfiguredInfo() {
        SwaggerConfig config = new SwaggerConfig();
        OpenAPI openAPI = config.custoOpenAPI();

        assertEquals("Employee API", openAPI.getInfo().getTitle());
        assertEquals("1.0", openAPI.getInfo().getVersion());
        assertEquals("Alejandro Gudino Zamora", openAPI.getInfo().getContact().getName());
    }
}

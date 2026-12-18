package com.diet.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OpenApiConfigTest {

    @Test
    void openApiHasTitleAndVersion() {
        OpenAPI api = new OpenApiConfig().dietApiOpenAPI();
        assertNotNull(api.getInfo());
        assertEquals("Diet API", api.getInfo().getTitle());
        assertEquals("v1", api.getInfo().getVersion());
    }
}

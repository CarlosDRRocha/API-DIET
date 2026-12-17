package com.diet.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Smoke test sem infraestrutura. O contextLoads gerado exigia PostgreSQL
 * real (DB_URL/DB_USER/DB_PASS), entao a suite nao rodava num clone limpo
 * nem em CI.
 */
class ApiApplicationTests {

    @Test
    void aplicacaoEhSpringBootApplication() {
        assertNotNull(ApiApplication.class.getAnnotation(SpringBootApplication.class));
    }
}

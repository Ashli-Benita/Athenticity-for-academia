package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.HealthResponseDto;
import com.academic.authenticityvalidator.service.HealthService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class HealthControllerTest {

    @Test
    void testGetHealthReturnsSuccessStatus() {
        HealthService healthService = new HealthService();
        HealthController controller = new HealthController(healthService);
        ResponseEntity<HealthResponseDto> response = controller.getHealth();

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("OK", response.getBody().getStatus());
        assertEquals("Academic Authenticity Validator backend is running", response.getBody().getMessage());
    }
}

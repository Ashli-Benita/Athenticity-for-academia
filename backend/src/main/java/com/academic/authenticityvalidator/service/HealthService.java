package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.dto.HealthResponseDto;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponseDto getHealthStatus() {
        return HealthResponseDto.builder()
                .status("OK")
                .message("Academic Authenticity Validator backend is running")
                .build();
    }
}

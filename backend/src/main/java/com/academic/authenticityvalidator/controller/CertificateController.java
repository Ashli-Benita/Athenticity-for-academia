package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.CertificateDto;
import com.academic.authenticityvalidator.service.CertificateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/certificate")
public class CertificateController {

    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificateDto> getCertificateById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(certificateService.getCertificateById(id));
    }
}

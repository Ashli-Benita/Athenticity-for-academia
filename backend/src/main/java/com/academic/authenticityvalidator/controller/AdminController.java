package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.entity.Admin;
import com.academic.authenticityvalidator.entity.VerificationHistory;
import com.academic.authenticityvalidator.repository.AdminRepository;
import com.academic.authenticityvalidator.repository.VerificationHistoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminRepository adminRepository;
    private final VerificationHistoryRepository historyRepository;

    public AdminController(AdminRepository adminRepository,
                           VerificationHistoryRepository historyRepository) {
        this.adminRepository = adminRepository;
        this.historyRepository = historyRepository;
    }

    @GetMapping("/users")
    public ResponseEntity<List<Admin>> getAllUsers() {
        return ResponseEntity.ok(adminRepository.findAll());
    }

    @GetMapping("/verifications")
    public ResponseEntity<List<VerificationHistory>> getAllVerifications() {
        return ResponseEntity.ok(historyRepository.findAllByOrderByVerifiedAtDesc());
    }

    @DeleteMapping("/history/{id}")
    public ResponseEntity<Void> deleteHistory(@PathVariable Long id) {
        if (historyRepository.existsById(id)) {
            historyRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

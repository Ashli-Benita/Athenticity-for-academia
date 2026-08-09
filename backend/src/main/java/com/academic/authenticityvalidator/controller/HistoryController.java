package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.VerificationHistoryDto;
import com.academic.authenticityvalidator.service.HistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping
    public ResponseEntity<List<VerificationHistoryDto>> getAllHistory() {
        return ResponseEntity.ok(historyService.getAllHistory());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistory(@PathVariable("id") Long id) {
        historyService.deleteHistoryById(id);
        return ResponseEntity.noContent().build();
    }
}

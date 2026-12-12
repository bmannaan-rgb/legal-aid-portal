package com.legalaid.controller;

import com.legalaid.model.LegalRight;
import com.legalaid.service.RightsService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for retrieving, filtering, and searching legal-rights information.
 */
@RestController
@RequestMapping("/api/rights")
public class RightsController {

    private final RightsService rightsService;

    public RightsController(RightsService rightsService) {
        this.rightsService = rightsService;
    }

    @GetMapping
    public ResponseEntity<List<LegalRight>> getAllRights() {
        return ResponseEntity.ok(rightsService.getAllRights());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LegalRight> getRightById(@PathVariable Long id) {
        return ResponseEntity.ok(rightsService.getRightById(id));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<LegalRight>> getRightsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(rightsService.getRightsByCategory(category));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        return ResponseEntity.ok(rightsService.getAllCategories());
    }

    @GetMapping("/search")
    public ResponseEntity<List<LegalRight>> searchRights(@RequestParam String keyword) {
        return ResponseEntity.ok(rightsService.searchRights(keyword));
    }
}

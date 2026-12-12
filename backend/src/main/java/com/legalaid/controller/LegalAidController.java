package com.legalaid.controller;

import com.legalaid.model.LegalAidInfo;
import com.legalaid.service.LegalAidService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for retrieving general free legal-aid information.
 */
@RestController
@RequestMapping("/api/legal-aid")
public class LegalAidController {

    private final LegalAidService legalAidService;

    public LegalAidController(LegalAidService legalAidService) {
        this.legalAidService = legalAidService;
    }

    @GetMapping
    public ResponseEntity<List<LegalAidInfo>> getAllLegalAidInfo() {
        return ResponseEntity.ok(legalAidService.getAllLegalAidInfo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LegalAidInfo> getLegalAidInfoById(@PathVariable Long id) {
        return ResponseEntity.ok(legalAidService.getLegalAidInfoById(id));
    }
}

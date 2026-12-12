package com.legalaid.service;

import com.legalaid.exception.ResourceNotFoundException;
import com.legalaid.model.LegalRight;
import com.legalaid.repository.RightsRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Business logic for retrieving, filtering, and searching legal-rights records.
 */
@Service
public class RightsService {

    private final RightsRepository rightsRepository;

    public RightsService(RightsRepository rightsRepository) {
        this.rightsRepository = rightsRepository;
    }

    public List<LegalRight> getAllRights() {
        return rightsRepository.findAll();
    }

    public LegalRight getRightById(Long id) {
        return rightsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Legal right not found with ID: " + id));
    }

    public List<LegalRight> getRightsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category must not be empty.");
        }
        return rightsRepository.findByCategoryIgnoreCase(category.trim());
    }

    public List<String> getAllCategories() {
        return rightsRepository.findDistinctCategories();
    }

    public List<LegalRight> searchRights(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("Search keyword must not be empty.");
        }
        return rightsRepository.searchByKeyword(keyword.trim());
    }
}

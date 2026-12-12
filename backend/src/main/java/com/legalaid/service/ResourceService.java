package com.legalaid.service;

import com.legalaid.exception.ResourceNotFoundException;
import com.legalaid.model.OfficialResource;
import com.legalaid.repository.ResourceRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Business logic for retrieving and searching verified official legal resources.
 */
@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    public List<OfficialResource> getAllResources() {
        return resourceRepository.findAll();
    }

    public OfficialResource getResourceById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Official resource not found with ID: " + id));
    }

    public List<OfficialResource> searchResources(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("Search keyword must not be empty.");
        }
        return resourceRepository.searchByKeyword(keyword.trim());
    }
}

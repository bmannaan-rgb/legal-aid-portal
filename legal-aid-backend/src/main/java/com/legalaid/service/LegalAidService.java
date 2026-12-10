package com.legalaid.service;

import com.legalaid.exception.ResourceNotFoundException;
import com.legalaid.model.LegalAidInfo;
import com.legalaid.repository.LegalAidRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Business logic for retrieving general free legal-aid information.
 */
@Service
public class LegalAidService {

    private final LegalAidRepository legalAidRepository;

    public LegalAidService(LegalAidRepository legalAidRepository) {
        this.legalAidRepository = legalAidRepository;
    }

    public List<LegalAidInfo> getAllLegalAidInfo() {
        return legalAidRepository.findAll();
    }

    public LegalAidInfo getLegalAidInfoById(Long id) {
        return legalAidRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Legal-aid information not found with ID: " + id));
    }
}

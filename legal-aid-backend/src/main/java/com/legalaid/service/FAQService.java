package com.legalaid.service;

import com.legalaid.exception.ResourceNotFoundException;
import com.legalaid.model.FAQ;
import com.legalaid.repository.FAQRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Business logic for retrieving and searching Frequently Asked Questions.
 */
@Service
public class FAQService {

    private final FAQRepository faqRepository;

    public FAQService(FAQRepository faqRepository) {
        this.faqRepository = faqRepository;
    }

    public List<FAQ> getAllFaqs() {
        return faqRepository.findAll();
    }

    public FAQ getFaqById(Long id) {
        return faqRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FAQ not found with ID: " + id));
    }

    public List<FAQ> searchFaqs(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("Search keyword must not be empty.");
        }
        return faqRepository.searchByKeyword(keyword.trim());
    }
}

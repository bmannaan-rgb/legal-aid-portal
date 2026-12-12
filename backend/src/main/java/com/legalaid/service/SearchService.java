package com.legalaid.service;

import com.legalaid.dto.SearchResponse;
import com.legalaid.dto.SearchResponse.SearchResultItem;
import com.legalaid.model.FAQ;
import com.legalaid.model.LegalAidInfo;
import com.legalaid.model.LegalRight;
import com.legalaid.model.OfficialResource;
import com.legalaid.repository.FAQRepository;
import com.legalaid.repository.LegalAidRepository;
import com.legalaid.repository.ResourceRepository;
import com.legalaid.repository.RightsRepository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Service;

/**
 * Keyword-based search service across legal rights, free legal-aid entries,
 * official resources, and FAQs.
 */
@Service
public class SearchService {

    private static final Set<String> STOP_WORDS = Set.of(
            "the", "and", "for", "with", "are", "how", "what", "who", "can", "from", "about"
    );

    private final RightsRepository rightsRepository;
    private final LegalAidRepository legalAidRepository;
    private final ResourceRepository resourceRepository;
    private final FAQRepository faqRepository;

    public SearchService(
            RightsRepository rightsRepository,
            LegalAidRepository legalAidRepository,
            ResourceRepository resourceRepository,
            FAQRepository faqRepository) {
        this.rightsRepository = rightsRepository;
        this.legalAidRepository = legalAidRepository;
        this.resourceRepository = resourceRepository;
        this.faqRepository = faqRepository;
    }

    public SearchResponse searchAll(String rawQuery) {
        if (rawQuery == null || rawQuery.trim().isEmpty()) {
            throw new IllegalArgumentException("Search query parameter 'q' must not be empty.");
        }

        String trimmedQuery = rawQuery.trim();
        if (trimmedQuery.length() > 200) {
            throw new IllegalArgumentException("Search query must not exceed 200 characters.");
        }

        Map<String, SearchResultItem> deduplicatedResults = new LinkedHashMap<>();

        // First search using the complete query phrase for highest relevance
        collectMatchesForTerm(trimmedQuery, deduplicatedResults);

        // Normalize punctuation so queries like "consumer, rights" still match individual keywords
        String cleanedQuery = trimmedQuery.toLowerCase()
                .replaceAll("[^a-z0-9\\s'-]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        if (!cleanedQuery.isEmpty() && !cleanedQuery.equalsIgnoreCase(trimmedQuery)) {
            collectMatchesForTerm(cleanedQuery, deduplicatedResults);
        }

        // If the query has multiple words, also match meaningful individual keywords
        String[] tokens = cleanedQuery.split("\\s+");
        if (tokens.length > 1) {
            for (String token : tokens) {
                if (token.length() >= 3 && !STOP_WORDS.contains(token)) {
                    collectMatchesForTerm(token, deduplicatedResults);
                }
            }
        }

        return new SearchResponse(trimmedQuery, new ArrayList<>(deduplicatedResults.values()));
    }

    private void collectMatchesForTerm(String term, Map<String, SearchResultItem> results) {
        for (LegalRight right : rightsRepository.searchByKeyword(term)) {
            results.putIfAbsent("RIGHT:" + right.getId(), new SearchResultItem(
                    right.getId(),
                    right.getTitle(),
                    right.getShortDescription(),
                    right.getCategory(),
                    "Legal Right",
                    "know-your-rights",
                    "/api/rights/" + right.getId()
            ));
        }

        for (LegalAidInfo aid : legalAidRepository.searchByKeyword(term)) {
            results.putIfAbsent("LEGAL_AID:" + aid.getId(), new SearchResultItem(
                    aid.getId(),
                    aid.getTitle(),
                    aid.getDescription(),
                    "Free Legal Aid",
                    "Free Legal Aid",
                    "free-legal-aid",
                    "/api/legal-aid/" + aid.getId()
            ));
        }

        for (OfficialResource resource : resourceRepository.searchByKeyword(term)) {
            results.putIfAbsent("RESOURCE:" + resource.getId(), new SearchResultItem(
                    resource.getId(),
                    resource.getOrganisationName(),
                    resource.getDescription(),
                    "Official Resource",
                    "Official Resource",
                    "contact-resources",
                    "/api/resources/" + resource.getId()
            ));
        }

        for (FAQ faq : faqRepository.searchByKeyword(term)) {
            results.putIfAbsent("FAQ:" + faq.getId(), new SearchResultItem(
                    faq.getId(),
                    faq.getQuestion(),
                    faq.getAnswer(),
                    faq.getCategory(),
                    "FAQ",
                    "faq",
                    "/api/faqs/" + faq.getId()
            ));
        }
    }
}

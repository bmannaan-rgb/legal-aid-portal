package com.legalaid.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

/**
 * Represents a legal right or awareness topic stored in the legal_rights table.
 */
@Entity
@Table(
    name = "legal_rights",
    indexes = {
        @Index(name = "idx_legal_rights_category", columnList = "category")
    }
)
public class LegalRight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(name = "short_description", nullable = false, length = 500)
    private String shortDescription;

    @Column(name = "detailed_explanation", nullable = false, columnDefinition = "TEXT")
    private String detailedExplanation;

    @Column(name = "relevant_legal_provision", length = 255)
    private String relevantLegalProvision;

    @Column(name = "official_source_name", nullable = false, length = 200)
    private String officialSourceName;

    @Column(name = "official_source_url", nullable = false, length = 500)
    private String officialSourceUrl;

    public LegalRight() {
    }

    public LegalRight(
            String title,
            String category,
            String shortDescription,
            String detailedExplanation,
            String relevantLegalProvision,
            String officialSourceName,
            String officialSourceUrl) {
        this.title = title;
        this.category = category;
        this.shortDescription = shortDescription;
        this.detailedExplanation = detailedExplanation;
        this.relevantLegalProvision = relevantLegalProvision;
        this.officialSourceName = officialSourceName;
        this.officialSourceUrl = officialSourceUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getDetailedExplanation() {
        return detailedExplanation;
    }

    public void setDetailedExplanation(String detailedExplanation) {
        this.detailedExplanation = detailedExplanation;
    }

    public String getRelevantLegalProvision() {
        return relevantLegalProvision;
    }

    public void setRelevantLegalProvision(String relevantLegalProvision) {
        this.relevantLegalProvision = relevantLegalProvision;
    }

    public String getOfficialSourceName() {
        return officialSourceName;
    }

    public void setOfficialSourceName(String officialSourceName) {
        this.officialSourceName = officialSourceName;
    }

    public String getOfficialSourceUrl() {
        return officialSourceUrl;
    }

    public void setOfficialSourceUrl(String officialSourceUrl) {
        this.officialSourceUrl = officialSourceUrl;
    }
}

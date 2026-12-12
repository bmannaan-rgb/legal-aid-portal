package com.legalaid.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Represents general information about free legal-aid services in India
 * stored in the legal_aid_services table.
 */
@Entity
@Table(name = "legal_aid_services")
public class LegalAidInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "available_services", nullable = false, columnDefinition = "TEXT")
    private String availableServices;

    @Column(name = "general_eligibility_info", nullable = false, columnDefinition = "TEXT")
    private String generalEligibilityInfo;

    @Column(name = "application_guidance", nullable = false, columnDefinition = "TEXT")
    private String applicationGuidance;

    @Column(name = "official_source", nullable = false, length = 200)
    private String officialSource;

    @Column(name = "official_source_url", nullable = false, length = 500)
    private String officialSourceUrl;

    public LegalAidInfo() {
    }

    public LegalAidInfo(
            String title,
            String description,
            String availableServices,
            String generalEligibilityInfo,
            String applicationGuidance,
            String officialSource,
            String officialSourceUrl) {
        this.title = title;
        this.description = description;
        this.availableServices = availableServices;
        this.generalEligibilityInfo = generalEligibilityInfo;
        this.applicationGuidance = applicationGuidance;
        this.officialSource = officialSource;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAvailableServices() {
        return availableServices;
    }

    public void setAvailableServices(String availableServices) {
        this.availableServices = availableServices;
    }

    public String getGeneralEligibilityInfo() {
        return generalEligibilityInfo;
    }

    public void setGeneralEligibilityInfo(String generalEligibilityInfo) {
        this.generalEligibilityInfo = generalEligibilityInfo;
    }

    public String getApplicationGuidance() {
        return applicationGuidance;
    }

    public void setApplicationGuidance(String applicationGuidance) {
        this.applicationGuidance = applicationGuidance;
    }

    public String getOfficialSource() {
        return officialSource;
    }

    public void setOfficialSource(String officialSource) {
        this.officialSource = officialSource;
    }

    public String getOfficialSourceUrl() {
        return officialSourceUrl;
    }

    public void setOfficialSourceUrl(String officialSourceUrl) {
        this.officialSourceUrl = officialSourceUrl;
    }
}

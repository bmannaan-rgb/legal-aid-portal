package com.legalaid.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Represents an official legal-aid organisation or government legal portal
 * stored in the official_resources table.
 */
@Entity
@Table(name = "official_resources")
public class OfficialResource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "organisation_name", nullable = false, length = 200)
    private String organisationName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "official_website_url", nullable = false, length = 500)
    private String officialWebsiteUrl;

    @Column(name = "contact_details", length = 500)
    private String contactDetails;

    @Column(length = 300)
    private String location;

    @Column(nullable = false, length = 200)
    private String source;

    public OfficialResource() {
    }

    public OfficialResource(
            String organisationName,
            String description,
            String officialWebsiteUrl,
            String contactDetails,
            String location,
            String source) {
        this.organisationName = organisationName;
        this.description = description;
        this.officialWebsiteUrl = officialWebsiteUrl;
        this.contactDetails = contactDetails;
        this.location = location;
        this.source = source;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrganisationName() {
        return organisationName;
    }

    public void setOrganisationName(String organisationName) {
        this.organisationName = organisationName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOfficialWebsiteUrl() {
        return officialWebsiteUrl;
    }

    public void setOfficialWebsiteUrl(String officialWebsiteUrl) {
        this.officialWebsiteUrl = officialWebsiteUrl;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}

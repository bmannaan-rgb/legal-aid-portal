-- =============================================================================
-- Manual MySQL Database Setup Script
-- Legal Aid & Rights Awareness Portal
-- =============================================================================

CREATE DATABASE IF NOT EXISTS legal_aid_portal
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE legal_aid_portal;

CREATE TABLE IF NOT EXISTS legal_rights (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    category VARCHAR(100) NOT NULL,
    short_description VARCHAR(500) NOT NULL,
    detailed_explanation TEXT NOT NULL,
    relevant_legal_provision VARCHAR(255) NULL,
    official_source_name VARCHAR(200) NOT NULL,
    official_source_url VARCHAR(500) NOT NULL,
    PRIMARY KEY (id),
    INDEX idx_legal_rights_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS legal_aid_services (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    available_services TEXT NOT NULL,
    general_eligibility_info TEXT NOT NULL,
    application_guidance TEXT NOT NULL,
    official_source VARCHAR(200) NOT NULL,
    official_source_url VARCHAR(500) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS official_resources (
    id BIGINT NOT NULL AUTO_INCREMENT,
    organisation_name VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    official_website_url VARCHAR(500) NOT NULL,
    contact_details VARCHAR(500) NULL,
    location VARCHAR(300) NULL,
    source VARCHAR(200) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS faqs (
    id BIGINT NOT NULL AUTO_INCREMENT,
    question VARCHAR(500) NOT NULL,
    answer TEXT NOT NULL,
    category VARCHAR(100) NOT NULL,
    PRIMARY KEY (id),
    INDEX idx_faqs_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

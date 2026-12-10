package com.legalaid.repository;

import com.legalaid.model.LegalAidInfo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for accessing legal_aid_services records.
 */
@Repository
public interface LegalAidRepository extends JpaRepository<LegalAidInfo, Long> {

    /**
     * Searches free legal-aid entries by keyword across title, description,
     * available services, general eligibility information, and application guidance.
     */
    @Query("""
            SELECT l FROM LegalAidInfo l
            WHERE LOWER(l.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(l.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(l.availableServices) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(l.generalEligibilityInfo) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(l.applicationGuidance) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<LegalAidInfo> searchByKeyword(@Param("keyword") String keyword);
}

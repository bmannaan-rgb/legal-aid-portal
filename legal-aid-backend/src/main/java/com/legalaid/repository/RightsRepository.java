package com.legalaid.repository;

import com.legalaid.model.LegalRight;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for accessing legal_rights records.
 */
@Repository
public interface RightsRepository extends JpaRepository<LegalRight, Long> {

    /**
     * Finds all legal rights matching the given category (case-insensitive).
     */
    List<LegalRight> findByCategoryIgnoreCase(String category);

    /**
     * Returns all distinct legal-right categories sorted alphabetically.
     */
    @Query("SELECT DISTINCT r.category FROM LegalRight r ORDER BY r.category ASC")
    List<String> findDistinctCategories();

    /**
     * Searches legal rights by matching a keyword against title, category,
     * short description, detailed explanation, or legal provision.
     */
    @Query("""
            SELECT r FROM LegalRight r
            WHERE LOWER(r.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(r.category) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(r.shortDescription) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(r.detailedExplanation) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(COALESCE(r.relevantLegalProvision, '')) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<LegalRight> searchByKeyword(@Param("keyword") String keyword);
}

package com.legalaid.repository;

import com.legalaid.model.FAQ;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for accessing faqs records.
 */
@Repository
public interface FAQRepository extends JpaRepository<FAQ, Long> {

    /**
     * Searches FAQs by matching a keyword against question, answer, or category.
     */
    @Query("""
            SELECT f FROM FAQ f
            WHERE LOWER(f.question) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(f.answer) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(f.category) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<FAQ> searchByKeyword(@Param("keyword") String keyword);
}

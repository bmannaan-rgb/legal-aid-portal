package com.legalaid.repository;

import com.legalaid.model.OfficialResource;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for accessing official_resources records.
 */
@Repository
public interface ResourceRepository extends JpaRepository<OfficialResource, Long> {

    /**
     * Searches official resources by organisation name, description, or location.
     */
    @Query("""
            SELECT o FROM OfficialResource o
            WHERE LOWER(o.organisationName) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(o.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(COALESCE(o.location, '')) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<OfficialResource> searchByKeyword(@Param("keyword") String keyword);
}

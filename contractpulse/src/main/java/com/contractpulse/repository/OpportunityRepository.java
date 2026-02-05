package com.contractpulse.repository;

import com.contractpulse.entity.Opportunity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OpportunityRepository extends JpaRepository<Opportunity, UUID> {

    Optional<Opportunity> findBySamOpportunityId(String samOpportunityId);

    boolean existsBySamOpportunityId(String samOpportunityId);

    Page<Opportunity> findByStatus(String status, Pageable pageable);

    List<Opportunity> findByPostedDateAfter(LocalDateTime date);

    @Query("SELECT o FROM Opportunity o WHERE " +
            "(:keyword IS NULL OR LOWER(o.title) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
            "(:naicsCode IS NULL OR o.naicsCode = :naicsCode) AND " +
            "(:setAsideCode IS NULL OR o.setAsideCode = :setAsideCode) AND " +
            "(:agency IS NULL OR o.agency = :agency) AND " +
            "(:state IS NULL OR o.placeOfPerformanceState = :state) AND " +
            "(:status IS NULL OR o.status = :status)")
    Page<Opportunity> searchOpportunities(
            @Param("keyword") String keyword,
            @Param("naicsCode") String naicsCode,
            @Param("setAsideCode") String setAsideCode,
            @Param("agency") String agency,
            @Param("state") String state,
            @Param("status") String status,
            Pageable pageable);
}
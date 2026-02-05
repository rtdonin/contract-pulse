package com.contractpulse.repository;

import com.contractpulse.entity.Favorite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, UUID> {

    Page<Favorite> findByUserId(UUID userId, Pageable pageable);

    Optional<Favorite> findByUserIdAndOpportunityId(UUID userId, UUID opportunityId);

    boolean existsByUserIdAndOpportunityId(UUID userId, UUID opportunityId);

    void deleteByUserIdAndOpportunityId(UUID userId, UUID opportunityId);
}
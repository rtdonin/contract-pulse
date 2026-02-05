package com.contractpulse.repository;

import com.contractpulse.entity.SavedSearch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface SavedSearchRepository extends JpaRepository<SavedSearch, UUID> {

    List<SavedSearch> findByUserId(UUID userId);

    List<SavedSearch> findByUserIdAndIsActiveTrue(UUID userId);

    List<SavedSearch> findByAlertEnabledTrueAndIsActiveTrue();
}
package com.contractpulse.repository;

import com.contractpulse.entity.AlertHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface AlertHistoryRepository extends JpaRepository<AlertHistory, UUID> {

    Page<AlertHistory> findBySavedSearchId(UUID savedSearchId, Pageable pageable);

    Page<AlertHistory> findBySavedSearchIdOrderBySentAtDesc(UUID savedSearchId, Pageable pageable);
}
package com.contractpulse.repository;

import com.contractpulse.entity.SyncLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SyncLogRepository extends JpaRepository<SyncLog, UUID> {

    Optional<SyncLog> findTopByOrderByStartedAtDesc();

    Optional<SyncLog> findTopByStatusOrderByStartedAtDesc(String status);
}
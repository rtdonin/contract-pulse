package com.contractpulse.service;

import com.contractpulse.entity.Opportunity;
import com.contractpulse.entity.SyncLog;
import com.contractpulse.repository.OpportunityRepository;
import com.contractpulse.repository.SyncLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SyncService {

    private final OpportunityRepository opportunityRepository;
    private final SyncLogRepository syncLogRepository;

    @Transactional
    public SyncLog startSync() {
        SyncLog syncLog = SyncLog.builder()
                .status("RUNNING")
                .build();
        return syncLogRepository.save(syncLog);
    }

    @Transactional
    public void completeSync(SyncLog syncLog, int fetched, int created, int updated) {
        syncLog.setStatus("COMPLETED");
        syncLog.setCompletedAt(LocalDateTime.now());
        syncLog.setRecordsFetched(fetched);
        syncLog.setRecordsCreated(created);
        syncLog.setRecordsUpdated(updated);
        syncLogRepository.save(syncLog);
        log.info("Sync completed: fetched={}, created={}, updated={}", fetched, created, updated);
    }

    @Transactional
    public void failSync(SyncLog syncLog, String errorMessage) {
        syncLog.setStatus("FAILED");
        syncLog.setCompletedAt(LocalDateTime.now());
        syncLog.setErrorMessage(errorMessage);
        syncLogRepository.save(syncLog);
        log.error("Sync failed: {}", errorMessage);
    }

    @Transactional
    public Opportunity saveOpportunity(Opportunity opportunity) {
        return opportunityRepository.findBySamOpportunityId(opportunity.getSamOpportunityId())
                .map(existing -> {
                    updateExistingOpportunity(existing, opportunity);
                    return opportunityRepository.save(existing);
                })
                .orElseGet(() -> opportunityRepository.save(opportunity));
    }

    private void updateExistingOpportunity(Opportunity existing, Opportunity updated) {
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setAgency(updated.getAgency());
        existing.setSubAgency(updated.getSubAgency());
        existing.setOffice(updated.getOffice());
        existing.setNaicsCode(updated.getNaicsCode());
        existing.setNaicsDescription(updated.getNaicsDescription());
        existing.setPscCode(updated.getPscCode());
        existing.setSetAsideType(updated.getSetAsideType());
        existing.setSetAsideCode(updated.getSetAsideCode());
        existing.setNoticeType(updated.getNoticeType());
        existing.setResponseDeadline(updated.getResponseDeadline());
        existing.setArchiveDate(updated.getArchiveDate());
        existing.setPostedDate(updated.getPostedDate());
        existing.setModifiedDate(updated.getModifiedDate());
        existing.setPlaceOfPerformanceCity(updated.getPlaceOfPerformanceCity());
        existing.setPlaceOfPerformanceState(updated.getPlaceOfPerformanceState());
        existing.setPlaceOfPerformanceZip(updated.getPlaceOfPerformanceZip());
        existing.setPlaceOfPerformanceCountry(updated.getPlaceOfPerformanceCountry());
        existing.setEstimatedValueLow(updated.getEstimatedValueLow());
        existing.setEstimatedValueHigh(updated.getEstimatedValueHigh());
        existing.setAwardAmount(updated.getAwardAmount());
        existing.setAwardeeName(updated.getAwardeeName());
        existing.setSourceUrl(updated.getSourceUrl());
        existing.setStatus(updated.getStatus());
    }

    public boolean isOpportunityNew(String samOpportunityId) {
        return !opportunityRepository.existsBySamOpportunityId(samOpportunityId);
    }
}
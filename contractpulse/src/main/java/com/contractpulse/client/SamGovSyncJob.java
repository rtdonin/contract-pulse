package com.contractpulse.client;

import com.contractpulse.entity.Opportunity;
import com.contractpulse.entity.SyncLog;
import com.contractpulse.service.SyncService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class SamGovSyncJob {

    private final SamGovClient samGovClient;
    private final SyncService syncService;

    private static final int BATCH_SIZE = 1000;

    @Scheduled(fixedRateString = "${sam.sync.interval:900000}")
    public void syncOpportunities() {
        log.info("Starting SAM.gov sync job");
        SyncLog syncLog = syncService.startSync();

        int totalFetched = 0;
        int totalCreated = 0;
        int totalUpdated = 0;

        try {
            LocalDateTime postedFrom = LocalDateTime.now().minusDays(7);
            LocalDateTime postedTo = LocalDateTime.now();
            int offset = 0;

            while (true) {
                List<Opportunity> opportunities = samGovClient.fetchOpportunities(
                        postedFrom, postedTo, BATCH_SIZE, offset);

                if (opportunities.isEmpty()) {
                    break;
                }

                for (Opportunity opp : opportunities) {
                    boolean isNew = syncService.isOpportunityNew(opp.getSamOpportunityId());
                    syncService.saveOpportunity(opp);

                    if (isNew) {
                        totalCreated++;
                    } else {
                        totalUpdated++;
                    }
                }

                totalFetched += opportunities.size();
                offset += BATCH_SIZE;

                if (opportunities.size() < BATCH_SIZE) {
                    break;
                }
            }

            syncService.completeSync(syncLog, totalFetched, totalCreated, totalUpdated);

        } catch (Exception e) {
            log.error("Sync job failed", e);
            syncService.failSync(syncLog, e.getMessage());
        }
    }
}
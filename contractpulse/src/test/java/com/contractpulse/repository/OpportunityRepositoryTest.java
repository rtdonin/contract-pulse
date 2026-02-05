package com.contractpulse.repository;

import com.contractpulse.entity.Opportunity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class OpportunityRepositoryTest {

    @Autowired
    private OpportunityRepository opportunityRepository;

    @Test
    void shouldFindBySamOpportunityId() {
        Opportunity opportunity = Opportunity.builder()
                .samOpportunityId("TEST-123")
                .noticeId("NOTICE-001")
                .title("Test Opportunity")
                .agency("DOD")
                .naicsCode("541330")
                .setAsideType("8A")
                .noticeType("Solicitation")
                .postedDate(LocalDateTime.now())
                .status("ACTIVE")
                .build();

        opportunityRepository.save(opportunity);

        Opportunity found = opportunityRepository.findBySamOpportunityId("TEST-123").orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("Test Opportunity");
    }
}
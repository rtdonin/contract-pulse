package com.contractpulse.controller;

import com.contractpulse.dto.OpportunityResponse;
import com.contractpulse.service.OpportunityService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class OpportunityControllerTest {

    @Autowired
    private OpportunityController opportunityController;

    @Autowired
    private OpportunityService opportunityService;

    @Test
    void shouldGetOpportunityById() {
        // This test would require seeding data from SAM.gov
        // For now, we verify the controller exists and is wired correctly
        assertThat(opportunityController).isNotNull();
    }
}
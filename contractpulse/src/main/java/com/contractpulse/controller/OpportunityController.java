package com.contractpulse.controller;

import com.contractpulse.dto.OpportunityResponse;
import com.contractpulse.dto.OpportunitySearchRequest;
import com.contractpulse.dto.PageResponse;
import com.contractpulse.service.OpportunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/opportunities")
@RequiredArgsConstructor
public class OpportunityController {

    private final OpportunityService opportunityService;

    @GetMapping("/{id}")
    public ResponseEntity<OpportunityResponse> getById(@PathVariable UUID id) {
        OpportunityResponse response = opportunityService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sam/{samOpportunityId}")
    public ResponseEntity<OpportunityResponse> getBySamId(@PathVariable String samOpportunityId) {
        OpportunityResponse response = opportunityService.getBySamId(samOpportunityId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<PageResponse<OpportunityResponse>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String naicsCode,
            @RequestParam(required = false) String setAsideCode,
            @RequestParam(required = false) String agency,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "postedDate") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        OpportunitySearchRequest request = OpportunitySearchRequest.builder()
                .keyword(keyword)
                .naicsCode(naicsCode)
                .setAsideCode(setAsideCode)
                .agency(agency)
                .state(state)
                .status(status)
                .page(page)
                .size(size)
                .sortBy(sortBy)
                .sortDirection(sortDirection)
                .build();

        PageResponse<OpportunityResponse> response = opportunityService.search(request);
        return ResponseEntity.ok(response);
    }
}
package com.contractpulse.service;

import com.contractpulse.dto.OpportunityResponse;
import com.contractpulse.dto.OpportunitySearchRequest;
import com.contractpulse.dto.PageResponse;
import com.contractpulse.entity.Opportunity;
import com.contractpulse.exception.ResourceNotFoundException;
import com.contractpulse.mapper.OpportunityMapper;
import com.contractpulse.repository.OpportunityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OpportunityService {

    private final OpportunityRepository opportunityRepository;
    private final OpportunityMapper opportunityMapper;

    public OpportunityResponse getById(UUID id) {
        Opportunity opportunity = opportunityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Opportunity", "id", id));
        return opportunityMapper.toResponse(opportunity);
    }

    public OpportunityResponse getBySamId(String samOpportunityId) {
        Opportunity opportunity = opportunityRepository.findBySamOpportunityId(samOpportunityId)
                .orElseThrow(() -> new ResourceNotFoundException("Opportunity", "samOpportunityId", samOpportunityId));
        return opportunityMapper.toResponse(opportunity);
    }

    public PageResponse<OpportunityResponse> search(OpportunitySearchRequest request) {
        Sort sort = Sort.by(
                request.getSortDirection().equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy()
        );

        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);

        Page<Opportunity> page = opportunityRepository.searchOpportunities(
                request.getKeyword(),
                request.getNaicsCode(),
                request.getSetAsideCode(),
                request.getAgency(),
                request.getState(),
                request.getStatus(),
                pageable
        );

        return PageResponse.<OpportunityResponse>builder()
                .content(page.getContent().stream().map(opportunityMapper::toResponse).toList())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
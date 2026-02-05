package com.contractpulse.mapper;

import com.contractpulse.dto.OpportunityResponse;
import com.contractpulse.entity.Opportunity;
import org.springframework.stereotype.Component;

@Component
public class OpportunityMapper {

    public OpportunityResponse toResponse(Opportunity opportunity) {
        return OpportunityResponse.builder()
                .id(opportunity.getId())
                .samOpportunityId(opportunity.getSamOpportunityId())
                .noticeId(opportunity.getNoticeId())
                .title(opportunity.getTitle())
                .description(opportunity.getDescription())
                .agency(opportunity.getAgency())
                .subAgency(opportunity.getSubAgency())
                .office(opportunity.getOffice())
                .naicsCode(opportunity.getNaicsCode())
                .naicsDescription(opportunity.getNaicsDescription())
                .pscCode(opportunity.getPscCode())
                .setAsideType(opportunity.getSetAsideType())
                .setAsideCode(opportunity.getSetAsideCode())
                .noticeType(opportunity.getNoticeType())
                .responseDeadline(opportunity.getResponseDeadline())
                .archiveDate(opportunity.getArchiveDate())
                .postedDate(opportunity.getPostedDate())
                .placeOfPerformanceCity(opportunity.getPlaceOfPerformanceCity())
                .placeOfPerformanceState(opportunity.getPlaceOfPerformanceState())
                .placeOfPerformanceZip(opportunity.getPlaceOfPerformanceZip())
                .placeOfPerformanceCountry(opportunity.getPlaceOfPerformanceCountry())
                .estimatedValueLow(opportunity.getEstimatedValueLow())
                .estimatedValueHigh(opportunity.getEstimatedValueHigh())
                .awardAmount(opportunity.getAwardAmount())
                .awardeeName(opportunity.getAwardeeName())
                .sourceUrl(opportunity.getSourceUrl())
                .status(opportunity.getStatus())
                .build();
    }
}
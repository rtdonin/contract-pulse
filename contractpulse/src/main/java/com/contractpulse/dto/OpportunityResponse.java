package com.contractpulse.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpportunityResponse {

    private UUID id;
    private String samOpportunityId;
    private String noticeId;
    private String title;
    private String description;
    private String agency;
    private String subAgency;
    private String office;
    private String naicsCode;
    private String naicsDescription;
    private String pscCode;
    private String setAsideType;
    private String setAsideCode;
    private String noticeType;
    private LocalDateTime responseDeadline;
    private LocalDateTime archiveDate;
    private LocalDateTime postedDate;
    private String placeOfPerformanceCity;
    private String placeOfPerformanceState;
    private String placeOfPerformanceZip;
    private String placeOfPerformanceCountry;
    private BigDecimal estimatedValueLow;
    private BigDecimal estimatedValueHigh;
    private BigDecimal awardAmount;
    private String awardeeName;
    private String sourceUrl;
    private String status;
}
package com.contractpulse.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpportunitySearchRequest {

    private String keyword;
    private String naicsCode;
    private String setAsideCode;
    private String agency;
    private String state;
    private String noticeType;
    private String status;
    private Integer page = 0;
    private Integer size = 20;
    private String sortBy = "postedDate";
    private String sortDirection = "desc";
}
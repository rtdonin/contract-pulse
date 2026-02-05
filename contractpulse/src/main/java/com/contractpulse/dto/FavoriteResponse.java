package com.contractpulse.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FavoriteResponse {

    private UUID id;
    private OpportunityResponse opportunity;
    private String notes;
    private LocalDateTime createdAt;
}
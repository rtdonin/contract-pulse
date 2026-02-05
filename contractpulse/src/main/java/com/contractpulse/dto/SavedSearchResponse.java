package com.contractpulse.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavedSearchResponse {

    private UUID id;
    private String name;
    private Map<String, Object> filters;
    private Boolean alertEnabled;
    private String alertFrequency;
    private LocalDateTime lastAlertedAt;
    private Integer lastResultCount;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
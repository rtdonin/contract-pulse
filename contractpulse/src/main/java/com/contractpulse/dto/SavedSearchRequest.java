package com.contractpulse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavedSearchRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Filters are required")
    private Map<String, Object> filters;

    private Boolean alertEnabled = false;

    private String alertFrequency = "DAILY";
}
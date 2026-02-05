package com.contractpulse.mapper;

import com.contractpulse.dto.SavedSearchResponse;
import com.contractpulse.entity.SavedSearch;
import org.springframework.stereotype.Component;

@Component
public class SavedSearchMapper {

    public SavedSearchResponse toResponse(SavedSearch savedSearch) {
        return SavedSearchResponse.builder()
                .id(savedSearch.getId())
                .name(savedSearch.getName())
                .filters(savedSearch.getFilters())
                .alertEnabled(savedSearch.getAlertEnabled())
                .alertFrequency(savedSearch.getAlertFrequency())
                .lastAlertedAt(savedSearch.getLastAlertedAt())
                .lastResultCount(savedSearch.getLastResultCount())
                .isActive(savedSearch.getIsActive())
                .createdAt(savedSearch.getCreatedAt())
                .build();
    }
}
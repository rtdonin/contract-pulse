package com.contractpulse.mapper;

import com.contractpulse.dto.FavoriteResponse;
import com.contractpulse.entity.Favorite;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FavoriteMapper {

    private final OpportunityMapper opportunityMapper;

    public FavoriteResponse toResponse(Favorite favorite) {
        return FavoriteResponse.builder()
                .id(favorite.getId())
                .opportunity(opportunityMapper.toResponse(favorite.getOpportunity()))
                .notes(favorite.getNotes())
                .createdAt(favorite.getCreatedAt())
                .build();
    }
}
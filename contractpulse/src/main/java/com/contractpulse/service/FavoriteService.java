package com.contractpulse.service;

import com.contractpulse.dto.FavoriteRequest;
import com.contractpulse.dto.FavoriteResponse;
import com.contractpulse.dto.PageResponse;
import com.contractpulse.entity.Favorite;
import com.contractpulse.entity.Opportunity;
import com.contractpulse.entity.User;
import com.contractpulse.exception.DuplicateResourceException;
import com.contractpulse.exception.ResourceNotFoundException;
import com.contractpulse.mapper.FavoriteMapper;
import com.contractpulse.repository.FavoriteRepository;
import com.contractpulse.repository.OpportunityRepository;
import com.contractpulse.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final OpportunityRepository opportunityRepository;
    private final FavoriteMapper favoriteMapper;

    @Transactional
    public FavoriteResponse create(UUID userId, FavoriteRequest request) {
        if (favoriteRepository.existsByUserIdAndOpportunityId(userId, request.getOpportunityId())) {
            throw new DuplicateResourceException("Favorite", "opportunityId", request.getOpportunityId());
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Opportunity opportunity = opportunityRepository.findById(request.getOpportunityId())
                .orElseThrow(() -> new ResourceNotFoundException("Opportunity", "id", request.getOpportunityId()));

        Favorite favorite = Favorite.builder()
                .user(user)
                .opportunity(opportunity)
                .notes(request.getNotes())
                .build();

        Favorite saved = favoriteRepository.save(favorite);
        return favoriteMapper.toResponse(saved);
    }

    public PageResponse<FavoriteResponse> getUserFavorites(UUID userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Favorite> favoritePage = favoriteRepository.findByUserId(userId, pageable);

        return PageResponse.<FavoriteResponse>builder()
                .content(favoritePage.getContent().stream().map(favoriteMapper::toResponse).toList())
                .page(favoritePage.getNumber())
                .size(favoritePage.getSize())
                .totalElements(favoritePage.getTotalElements())
                .totalPages(favoritePage.getTotalPages())
                .last(favoritePage.isLast())
                .build();
    }

    @Transactional
    public void delete(UUID userId, UUID opportunityId) {
        if (!favoriteRepository.existsByUserIdAndOpportunityId(userId, opportunityId)) {
            throw new ResourceNotFoundException("Favorite", "opportunityId", opportunityId);
        }
        favoriteRepository.deleteByUserIdAndOpportunityId(userId, opportunityId);
    }
}
package com.contractpulse.service;

import com.contractpulse.dto.SavedSearchRequest;
import com.contractpulse.dto.SavedSearchResponse;
import com.contractpulse.entity.SavedSearch;
import com.contractpulse.entity.User;
import com.contractpulse.exception.ResourceNotFoundException;
import com.contractpulse.mapper.SavedSearchMapper;
import com.contractpulse.repository.SavedSearchRepository;
import com.contractpulse.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SavedSearchService {

    private final SavedSearchRepository savedSearchRepository;
    private final UserRepository userRepository;
    private final SavedSearchMapper savedSearchMapper;

    @Transactional
    public SavedSearchResponse create(UUID userId, SavedSearchRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        SavedSearch savedSearch = SavedSearch.builder()
                .user(user)
                .name(request.getName())
                .filters(request.getFilters())
                .alertEnabled(request.getAlertEnabled())
                .alertFrequency(request.getAlertFrequency())
                .build();

        SavedSearch saved = savedSearchRepository.save(savedSearch);
        return savedSearchMapper.toResponse(saved);
    }

    public List<SavedSearchResponse> getUserSavedSearches(UUID userId) {
        return savedSearchRepository.findByUserIdAndIsActiveTrue(userId)
                .stream()
                .map(savedSearchMapper::toResponse)
                .toList();
    }

    public SavedSearchResponse getById(UUID id) {
        SavedSearch savedSearch = savedSearchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SavedSearch", "id", id));
        return savedSearchMapper.toResponse(savedSearch);
    }

    @Transactional
    public SavedSearchResponse update(UUID id, SavedSearchRequest request) {
        SavedSearch savedSearch = savedSearchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SavedSearch", "id", id));

        savedSearch.setName(request.getName());
        savedSearch.setFilters(request.getFilters());
        savedSearch.setAlertEnabled(request.getAlertEnabled());
        savedSearch.setAlertFrequency(request.getAlertFrequency());

        SavedSearch updated = savedSearchRepository.save(savedSearch);
        return savedSearchMapper.toResponse(updated);
    }

    @Transactional
    public void delete(UUID id) {
        SavedSearch savedSearch = savedSearchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SavedSearch", "id", id));
        savedSearch.setIsActive(false);
        savedSearchRepository.save(savedSearch);
    }
}
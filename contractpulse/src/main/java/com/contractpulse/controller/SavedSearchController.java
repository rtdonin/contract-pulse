package com.contractpulse.controller;

import com.contractpulse.dto.SavedSearchRequest;
import com.contractpulse.dto.SavedSearchResponse;
import com.contractpulse.service.SavedSearchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/saved-searches")
@RequiredArgsConstructor
public class SavedSearchController {

    private final SavedSearchService savedSearchService;
    private final com.contractpulse.repository.UserRepository userRepository;

    @PostMapping
    public ResponseEntity<SavedSearchResponse> create(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody SavedSearchRequest request) {

        UUID userId = getUserId(userDetails);
        SavedSearchResponse response = savedSearchService.create(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<SavedSearchResponse>> getAll(@AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = getUserId(userDetails);
        List<SavedSearchResponse> response = savedSearchService.getUserSavedSearches(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SavedSearchResponse> getById(@PathVariable UUID id) {
        SavedSearchResponse response = savedSearchService.getById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SavedSearchResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody SavedSearchRequest request) {

        SavedSearchResponse response = savedSearchService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        savedSearchService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private UUID getUserId(UserDetails userDetails) {
        return userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow()
                .getId();
    }
}
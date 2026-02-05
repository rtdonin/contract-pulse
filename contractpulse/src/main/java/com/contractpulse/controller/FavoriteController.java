package com.contractpulse.controller;

import com.contractpulse.dto.FavoriteRequest;
import com.contractpulse.dto.FavoriteResponse;
import com.contractpulse.dto.PageResponse;
import com.contractpulse.service.FavoriteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final com.contractpulse.repository.UserRepository userRepository;

    @PostMapping
    public ResponseEntity<FavoriteResponse> create(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody FavoriteRequest request) {

        UUID userId = getUserId(userDetails);
        FavoriteResponse response = favoriteService.create(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<PageResponse<FavoriteResponse>> getAll(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        UUID userId = getUserId(userDetails);
        PageResponse<FavoriteResponse> response = favoriteService.getUserFavorites(userId, page, size);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{opportunityId}")
    public ResponseEntity<Void> delete(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable UUID opportunityId) {

        UUID userId = getUserId(userDetails);
        favoriteService.delete(userId, opportunityId);
        return ResponseEntity.noContent().build();
    }

    private UUID getUserId(UserDetails userDetails) {
        return userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow()
                .getId();
    }
}
package com.contractpulse.repository;

import com.contractpulse.entity.Favorite;
import com.contractpulse.entity.Opportunity;
import com.contractpulse.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class FavoriteRepositoryTest {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OpportunityRepository opportunityRepository;

    @Test
    void shouldFindByUserIdAndOpportunityId() {
        User user = User.builder()
                .email("test@example.com")
                .passwordHash("hash")
                .firstName("John")
                .lastName("Doe")
                .emailVerified(false)
                .isActive(true)
                .role("USER")
                .tier("FREE")
                .build();
        userRepository.save(user);

        Opportunity opportunity = Opportunity.builder()
                .samOpportunityId("OPP-123")
                .noticeId("NOTICE-001")
                .title("Test Opp")
                .agency("DOD")
                .noticeType("Solicitation")
                .status("ACTIVE")
                .build();
        opportunityRepository.save(opportunity);

        Favorite favorite = Favorite.builder()
                .user(user)
                .opportunity(opportunity)
                .build();
        favoriteRepository.save(favorite);

        Favorite found = favoriteRepository.findByUserIdAndOpportunityId(
                user.getId(),
                opportunity.getId()
        ).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getUser().getEmail()).isEqualTo("test@example.com");
    }
}
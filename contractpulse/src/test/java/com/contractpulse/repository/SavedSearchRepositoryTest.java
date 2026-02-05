package com.contractpulse.repository;

import com.contractpulse.entity.SavedSearch;
import com.contractpulse.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class SavedSearchRepositoryTest {

    @Autowired
    private SavedSearchRepository savedSearchRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldFindByUserIdAndIsActiveTrue() {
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

        Map<String, Object> filters = new HashMap<>();
        filters.put("keywords", "software development");
        filters.put("naicsCode", "541330");

        SavedSearch search = SavedSearch.builder()
                .user(user)
                .name("IT Contracts")
                .filters(filters)
                .alertEnabled(false)
                .alertFrequency("DAILY")
                .isActive(true)
                .build();
        savedSearchRepository.save(search);

        List<SavedSearch> found = savedSearchRepository.findByUserIdAndIsActiveTrue(user.getId());

        assertThat(found).hasSize(1);
        assertThat(found.get(0).getName()).isEqualTo("IT Contracts");
    }
}
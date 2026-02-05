package com.contractpulse.client;

import com.contractpulse.config.SamApiConfig;
import com.contractpulse.entity.Opportunity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Component
@RequiredArgsConstructor
@Slf4j
public class SamGovClient {

    private final RestTemplate restTemplate;
    private final SamApiConfig samApiConfig;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    public List<Opportunity> fetchOpportunities(LocalDateTime postedFrom, LocalDateTime postedTo, int limit, int offset) {
        String url = UriComponentsBuilder.fromUriString(samApiConfig.getBaseUrl())
                .queryParam("api_key", samApiConfig.getKey())
                .queryParam("postedFrom", postedFrom.format(DATE_FORMAT))
                .queryParam("postedTo", postedTo.format(DATE_FORMAT))
                .queryParam("limit", limit)
                .queryParam("offset", offset)
                .build()
                .toUriString();

        log.info("Fetching opportunities from SAM.gov: offset={}, limit={}", offset, limit);

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            return mapResponseToOpportunities(response);
        } catch (Exception e) {
            log.error("Error fetching from SAM.gov: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch from SAM.gov", e);
        }
    }

    @SuppressWarnings("unchecked")
    private List<Opportunity> mapResponseToOpportunities(Map<String, Object> response) {
        if (response == null || !response.containsKey("opportunitiesData")) {
            return Collections.emptyList();
        }

        List<Map<String, Object>> data = (List<Map<String, Object>>) response.get("opportunitiesData");
        List<Opportunity> opportunities = new ArrayList<>();

        for (Map<String, Object> item : data) {
            try {
                Opportunity opp = mapToOpportunity(item);
                opportunities.add(opp);
            } catch (Exception e) {
                log.warn("Failed to map opportunity: {}", e.getMessage());
            }
        }

        return opportunities;
    }

    @SuppressWarnings("unchecked")
    private Opportunity mapToOpportunity(Map<String, Object> item) {
        return Opportunity.builder()
                .samOpportunityId(getString(item, "noticeId"))
                .noticeId(getString(item, "noticeId"))
                .title(getString(item, "title"))
                .description(getString(item, "description"))
                .agency(getString(item, "fullParentPathName"))
                .naicsCode(getString(item, "naicsCode"))
                .setAsideType(getString(item, "setAside"))
                .setAsideCode(getString(item, "setAsideCode"))
                .noticeType(getString(item, "type"))
                .responseDeadline(parseDateTime(getString(item, "responseDeadLine")))
                .archiveDate(parseDateTime(getString(item, "archiveDate")))
                .postedDate(parseDateTime(getString(item, "postedDate")))
                .sourceUrl(getString(item, "uiLink"))
                .status("ACTIVE")
                .build();
    }

    private String getString(Map<String, Object> map, String key) {
        Object value = map.get(key);
        return value != null ? value.toString() : null;
    }

    private LocalDateTime parseDateTime(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) {
            return null;
        }
        try {
            return LocalDateTime.parse(dateStr.substring(0, 19));
        } catch (Exception e) {
            return null;
        }
    }
}
package com.contractpulse.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "opportunities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Opportunity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "sam_opportunity_id", nullable = false, unique = true)
    private String samOpportunityId;

    @Column(name = "notice_id")
    private String noticeId;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String agency;

    @Column(name = "sub_agency")
    private String subAgency;

    private String office;

    @Column(name = "naics_code", length = 10)
    private String naicsCode;

    @Column(name = "naics_description")
    private String naicsDescription;

    @Column(name = "psc_code", length = 10)
    private String pscCode;

    @Column(name = "set_aside_type", length = 100)
    private String setAsideType;

    @Column(name = "set_aside_code", length = 20)
    private String setAsideCode;

    @Column(name = "notice_type", nullable = false, length = 50)
    private String noticeType;

    @Column(name = "response_deadline")
    private LocalDateTime responseDeadline;

    @Column(name = "archive_date")
    private LocalDateTime archiveDate;

    @Column(name = "posted_date")
    private LocalDateTime postedDate;

    @Column(name = "modified_date")
    private LocalDateTime modifiedDate;

    @Column(name = "place_of_performance_city", length = 100)
    private String placeOfPerformanceCity;

    @Column(name = "place_of_performance_state", length = 50)
    private String placeOfPerformanceState;

    @Column(name = "place_of_performance_zip", length = 20)
    private String placeOfPerformanceZip;

    @Column(name = "place_of_performance_country", length = 100)
    private String placeOfPerformanceCountry;

    @Column(name = "estimated_value_low", precision = 15, scale = 2)
    private BigDecimal estimatedValueLow;

    @Column(name = "estimated_value_high", precision = 15, scale = 2)
    private BigDecimal estimatedValueHigh;

    @Column(name = "award_amount", precision = 15, scale = 2)
    private BigDecimal awardAmount;

    @Column(name = "awardee_name")
    private String awardeeName;

    @Column(name = "source_url", length = 500)
    private String sourceUrl;

    @Column(nullable = false, length = 50)
    private String status = "ACTIVE";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
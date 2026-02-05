package com.contractpulse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "naics_codes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NaicsCode {

    @Id
    @Column(length = 10)
    private String code;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String sector;
}
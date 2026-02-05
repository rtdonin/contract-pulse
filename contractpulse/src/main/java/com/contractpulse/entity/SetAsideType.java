package com.contractpulse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "set_aside_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SetAsideType {

    @Id
    @Column(length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;
}
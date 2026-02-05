package com.contractpulse.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private UUID id;
    private String email;
    private String firstName;
    private String lastName;
    private String companyName;
    private String phone;
    private String role;
    private String tier;
    private Boolean emailVerified;
    private LocalDateTime createdAt;
}
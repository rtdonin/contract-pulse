package com.contractpulse.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "sam.api")
@Getter
@Setter
public class SamApiConfig {

    private String baseUrl;
    private String key;
}
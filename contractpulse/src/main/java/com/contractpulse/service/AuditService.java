package com.contractpulse.service;

import com.contractpulse.entity.AuditLog;
import com.contractpulse.entity.User;
import com.contractpulse.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public void log(User user, String action, String entityType, UUID entityId, String ipAddress, String userAgent, Map<String, Object> details) {
        AuditLog auditLog = AuditLog.builder()
                .user(user)
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .details(details)
                .build();
        auditLogRepository.save(auditLog);
    }

    public void log(String action, String entityType, UUID entityId) {
        AuditLog auditLog = AuditLog.builder()
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .build();
        auditLogRepository.save(auditLog);
    }
}
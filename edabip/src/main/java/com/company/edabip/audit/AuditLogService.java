package com.company.edabip.audit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogRepository repository;

    public void log(String username, String action, String endpoint) {

        AuditLog log = new AuditLog();
        log.setUsername(username);
        log.setAction(action);
        log.setEndpoint(endpoint);
        log.setTimestamp(LocalDateTime.now());

        repository.save(log);
    }
}
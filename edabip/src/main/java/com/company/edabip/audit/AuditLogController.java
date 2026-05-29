package com.company.edabip.audit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditLogController {

    @Autowired
    private AuditLogRepository repository;

    @GetMapping("/logs")
    public List<AuditLog> getAllLogs() {
        return repository.findAll();
    }
}
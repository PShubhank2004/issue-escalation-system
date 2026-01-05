package com.shubhank.issuesystem.issue_escalation_system.service;


import com.shubhank.issuesystem.issue_escalation_system.model.AuditLog;
import com.shubhank.issuesystem.issue_escalation_system.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository repository;

    public AuditService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void log(String entity, Long entityId, String action, String user) {

        AuditLog log = new AuditLog();
        log.setEntityName(entity);
        log.setEntityId(entityId);
        log.setAction(action);
        log.setPerformedBy(user);
        log.setPerformedAt(LocalDateTime.now());

        repository.save(log);
    }
}

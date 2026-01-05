package com.shubhank.issuesystem.issue_escalation_system.repository;

import com.shubhank.issuesystem.issue_escalation_system.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByEntityId(Long entityId);

}

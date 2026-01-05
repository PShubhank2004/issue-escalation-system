package com.shubhank.issuesystem.issue_escalation_system.controller;




import com.shubhank.issuesystem.issue_escalation_system.model.AuditLog;
import com.shubhank.issuesystem.issue_escalation_system.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogController {

    private final AuditLogRepository repository;

    public AuditLogController(AuditLogRepository repository) {
        this.repository = repository;
    }

    // 🔹 Get all audit logs (admin / internal use)
    @GetMapping
    public List<AuditLog> getAll() {
        return repository.findAll();
    }

    // 🔹 Get audit logs for a specific issue
    @GetMapping("/issue/{issueId}")
    public List<AuditLog> getByIssue(@PathVariable Long issueId) {
        return repository.findByEntityId(issueId);
    }
}

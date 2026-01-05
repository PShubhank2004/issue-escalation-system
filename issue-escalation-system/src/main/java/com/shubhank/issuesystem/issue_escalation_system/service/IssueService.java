package com.shubhank.issuesystem.issue_escalation_system.service;
import com.shubhank.issuesystem.issue_escalation_system.dto.IssueRequestDTO;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.EscalationLevel;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.IssueStatus;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.Priority;
import com.shubhank.issuesystem.issue_escalation_system.model.*;
import com.shubhank.issuesystem.issue_escalation_system.repository.*;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final SlaPolicyService slaPolicyService;
    private final EscalationService escalationService;
    private final AuditService auditService;

    public IssueService(IssueRepository issueRepository,
                        UserRepository userRepository,
                        DepartmentRepository departmentRepository,SlaPolicyService slaPolicyService,EscalationService escalationService,AuditService auditService) {
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.slaPolicyService = slaPolicyService;
        this.escalationService = escalationService;
        this.auditService= auditService;
    }

    public Issue createIssue(IssueRequestDTO dto) {

        User creator = userRepository.findById(dto.getCreatorId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Department dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));



        Issue issue = new Issue();
        issue.setTitle(dto.getTitle());
        issue.setDescription(dto.getDescription());
        issue.setPriority(
                Priority.valueOf(dto.getPriority().toUpperCase())
        );
        issue.setStatus(IssueStatus.OPEN);
        issue.setCreatedAt(LocalDateTime.now());
        issue.setCreatedBy(creator);
        issue.setDepartment(dept);


        int slaHours = slaPolicyService.getSlaHours(dept, issue.getPriority());
        issue.setSlaDeadline(
                issue.getCreatedAt().plusHours(slaHours)
        );

        Issue savedIssue = issueRepository.save(issue);

        auditService.log(
                "Issue",
                savedIssue.getId(),
                "CREATED",
                creator.getUsername()
        );


        //return issueRepository.save(issue);
        return savedIssue;





    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
    }

    public Issue updateStatus(Long id, String status) {
        Issue issue = getIssueById(id);
        issue.setStatus(IssueStatus.valueOf(status.toUpperCase()));

        auditService.log(
                "Issue",
                issue.getId(),
                "STATUS_CHANGED_TO_" + status,
                "SYSTEM"
        );

        return issueRepository.save(issue);
    }


    /*public Issue checkAndEscalate(Long issueId) {

        Issue issue = getIssueById(issueId);

        if (escalationService.isSlaBreached(issue)) {
            escalationService.escalate(issue);
            return issueRepository.save(issue);
        }

        auditService.log(
                "Issue",
                issue.getId(),
                "ESCALATED_TO_" + issue.getEscalationLevel(),
                "SYSTEM"
        );


        return issue;
    }*/
    @Transactional
    public Issue checkAndEscalate(Long issueId) {

        Issue issue = getIssueById(issueId);

        if (!escalationService.isSlaBreached(issue)) {
            return issue; // no escalation → no audit
        }

        EscalationLevel before = issue.getEscalationLevel();

        escalationService.escalate(issue);

        Issue savedIssue = issueRepository.save(issue);

        EscalationLevel after = savedIssue.getEscalationLevel();

        // Log only if escalation level actually changed
        if (before != after) {
            auditService.log(
                    "Issue",
                    savedIssue.getId(),
                    "ESCALATED_TO_" + after,
                    "SYSTEM"
            );
        }

        return savedIssue;
    }


}


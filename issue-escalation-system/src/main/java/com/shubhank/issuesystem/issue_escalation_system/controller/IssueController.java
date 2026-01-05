package com.shubhank.issuesystem.issue_escalation_system.controller;
import com.shubhank.issuesystem.issue_escalation_system.dto.IssueRequestDTO;
import com.shubhank.issuesystem.issue_escalation_system.model.Issue;
import com.shubhank.issuesystem.issue_escalation_system.service.IssueService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }
    @PostMapping
    public Issue createIssue(@RequestBody IssueRequestDTO dto) {
        return issueService.createIssue(dto);
    }
    @GetMapping
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }
    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    @PutMapping("/{id}/status")
    public Issue updateIssueStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return issueService.updateStatus(id, status);
    }

    @PutMapping("/{id}/escalate")
    public Issue escalate(@PathVariable Long id) {
        return issueService.checkAndEscalate(id);
    }


}

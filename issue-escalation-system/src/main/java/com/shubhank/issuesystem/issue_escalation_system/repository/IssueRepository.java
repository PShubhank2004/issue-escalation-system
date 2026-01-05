package com.shubhank.issuesystem.issue_escalation_system.repository;


import com.shubhank.issuesystem.issue_escalation_system.model.enums.IssueStatus;
import com.shubhank.issuesystem.issue_escalation_system.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByStatus(IssueStatus status);

   // List<Issue> findByDepartmentId(Long departmentId);
}

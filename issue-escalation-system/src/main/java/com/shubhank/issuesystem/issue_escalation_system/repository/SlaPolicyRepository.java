package com.shubhank.issuesystem.issue_escalation_system.repository;

import com.shubhank.issuesystem.issue_escalation_system.model.Department;
import com.shubhank.issuesystem.issue_escalation_system.model.SlaPolicy;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.Priority;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SlaPolicyRepository extends JpaRepository<SlaPolicy, Long> {
    Optional<SlaPolicy> findByDepartmentAndPriority(Department department, Priority priority);
}

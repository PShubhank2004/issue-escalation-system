package com.shubhank.issuesystem.issue_escalation_system.repository;

import com.shubhank.issuesystem.issue_escalation_system.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}

package com.shubhank.issuesystem.issue_escalation_system.service;


import com.shubhank.issuesystem.issue_escalation_system.model.Department;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.Priority;
import com.shubhank.issuesystem.issue_escalation_system.repository.SlaPolicyRepository;
import org.springframework.stereotype.Service;

@Service
public class SlaPolicyService {

    private final SlaPolicyRepository repository;

    public SlaPolicyService(SlaPolicyRepository repository) {
        this.repository = repository;
    }

    public int getSlaHours(Department department, Priority priority) {
        return repository.findByDepartmentAndPriority(department, priority)
                .orElseThrow(() -> new RuntimeException("SLA policy not defined"))
                .getSlaHours();
    }
}

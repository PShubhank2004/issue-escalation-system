package com.shubhank.issuesystem.issue_escalation_system.controller;

import com.shubhank.issuesystem.issue_escalation_system.model.Department;
import com.shubhank.issuesystem.issue_escalation_system.model.SlaPolicy;
import com.shubhank.issuesystem.issue_escalation_system.repository.DepartmentRepository;
import com.shubhank.issuesystem.issue_escalation_system.repository.SlaPolicyRepository;
import com.shubhank.issuesystem.issue_escalation_system.service.SlaPolicyService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/sla-policies")
public class SlaPolicyController {

    private final SlaPolicyRepository repository;
    private final DepartmentRepository departmentRepository;


    public SlaPolicyController(SlaPolicyRepository repository,
                               DepartmentRepository departmentRepository) {
        this.repository = repository;
        this.departmentRepository = departmentRepository;
    }


    @PostMapping
    public SlaPolicy create(@RequestBody SlaPolicy policy) {
        Long deptId = policy.getDepartment().getId();
        Department dept = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        policy.setDepartment(dept);


        return repository.save(policy);



    }
}

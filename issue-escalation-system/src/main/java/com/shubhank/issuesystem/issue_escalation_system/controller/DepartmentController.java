package com.shubhank.issuesystem.issue_escalation_system.controller;

import com.shubhank.issuesystem.issue_escalation_system.model.Department;
import com.shubhank.issuesystem.issue_escalation_system.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Department create(@RequestBody Department d) {
        return repository.save(d);
    }

    @GetMapping
    public List<Department> getAll() {
        return repository.findAll();
    }
}

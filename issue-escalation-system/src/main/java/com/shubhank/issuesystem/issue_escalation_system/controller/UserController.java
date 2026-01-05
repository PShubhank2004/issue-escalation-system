package com.shubhank.issuesystem.issue_escalation_system.controller;

import com.shubhank.issuesystem.issue_escalation_system.model.Department;
import com.shubhank.issuesystem.issue_escalation_system.model.User;
import com.shubhank.issuesystem.issue_escalation_system.repository.DepartmentRepository;
import com.shubhank.issuesystem.issue_escalation_system.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public UserController(UserRepository userRepository,
                          DepartmentRepository departmentRepository) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        Long deptId = user.getDepartment().getId();
        Department dept = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        user.setDepartment(dept);
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> getAll() {
        return userRepository.findAll();
    }
}


package com.shubhank.issuesystem.issue_escalation_system.repository;

import com.shubhank.issuesystem.issue_escalation_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

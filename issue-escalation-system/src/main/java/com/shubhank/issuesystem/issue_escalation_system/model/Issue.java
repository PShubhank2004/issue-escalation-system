package com.shubhank.issuesystem.issue_escalation_system.model;

import com.shubhank.issuesystem.issue_escalation_system.model.enums.EscalationLevel;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.IssueStatus;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.Priority;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Data // This generates Getters, Setters, toString, and Equals
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "issues")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private IssueStatus status;


    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private LocalDateTime createdAt;
    private LocalDateTime slaDeadline;

    @Enumerated(EnumType.STRING)
    private EscalationLevel escalationLevel;

}

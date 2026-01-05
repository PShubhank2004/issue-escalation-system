package com.shubhank.issuesystem.issue_escalation_system.model;


import com.shubhank.issuesystem.issue_escalation_system.model.enums.Priority;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // This generates Getters, Setters, toString, and Equals
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sla_policies",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"department_id", "priority"}
        ))
public class SlaPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private Integer slaHours;


}

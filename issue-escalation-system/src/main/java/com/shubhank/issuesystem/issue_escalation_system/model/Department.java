package com.shubhank.issuesystem.issue_escalation_system.model;


import jakarta.persistence.*;
import lombok.*;

@Data // This generates Getters, Setters, toString, and Equals
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    // getters & setters
}





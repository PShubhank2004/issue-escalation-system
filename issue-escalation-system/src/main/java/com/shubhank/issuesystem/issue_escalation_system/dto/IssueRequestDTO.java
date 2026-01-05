package com.shubhank.issuesystem.issue_escalation_system.dto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor // Generates an empty constructor
@AllArgsConstructor
public class IssueRequestDTO {
    private String title;
    private String description;
    private String priority;
    private Long creatorId;
    private Long departmentId;

}
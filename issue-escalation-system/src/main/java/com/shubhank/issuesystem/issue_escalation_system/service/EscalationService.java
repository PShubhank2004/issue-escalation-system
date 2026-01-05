package com.shubhank.issuesystem.issue_escalation_system.service;


import com.shubhank.issuesystem.issue_escalation_system.model.Issue;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.EscalationLevel;
import com.shubhank.issuesystem.issue_escalation_system.model.enums.IssueStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EscalationService {

    public boolean isSlaBreached(Issue issue) {
        return issue.getSlaDeadline().isBefore(LocalDateTime.now());
    }

    public void escalate(Issue issue) {

        if (issue.getEscalationLevel() == null) {
            issue.setEscalationLevel(EscalationLevel.LEVEL_1);
        } else {
            switch (issue.getEscalationLevel()) {
                case LEVEL_1 -> issue.setEscalationLevel(EscalationLevel.LEVEL_2);
                case LEVEL_2 -> issue.setEscalationLevel(EscalationLevel.LEVEL_3);
                case LEVEL_3 -> {
                    // max level reached → no further escalation
                }
            }
        }

        issue.setStatus(IssueStatus.ESCALATED);
    }
}

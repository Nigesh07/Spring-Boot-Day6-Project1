package com.day6.service;

import java.util.ArrayList;
import java.util.List;

import com.day6.exception.EmptyTitleException;
import com.day6.exception.InvalidSeverityException;
import com.day6.model.Bug;
import com.day6.model.Issue;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue)
            throws EmptyTitleException,
            InvalidSeverityException {

        if (issue.getTitle() == null ||
                issue.getTitle().trim().isEmpty()) {

            throw new EmptyTitleException(
                    "Title cannot be empty");
        }

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            String severity = bug.getSeverity();

            if (!severity.equalsIgnoreCase("Low")
                    && !severity.equalsIgnoreCase("Medium")
                    && !severity.equalsIgnoreCase("High")) {

                throw new InvalidSeverityException(
                        "Invalid Severity");
            }
        }

        issues.add(issue);

        System.out.println("Issue Added Successfully");
    }

    public void displayAllIssues() {

        if (issues.isEmpty()) {

            System.out.println("No Issues Found");
            return;
        }

        for (Issue issue : issues) {

            issue.displayDetails();
        }
    }
}
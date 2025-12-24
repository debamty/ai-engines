package com.example.aiengines.model;

public record ScholarshipDecision(
        boolean scholarshipEligible,
        RuleChecks ruleChecks,
        String eligibilityReason
) {
    public record RuleChecks(
            boolean grade,
            boolean attendance,
            boolean income
    ) {
    }
}

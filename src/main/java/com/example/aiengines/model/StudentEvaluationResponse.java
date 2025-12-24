package com.example.aiengines.model;

public record StudentEvaluationResponse(
        StudentProfile student,
        ScholarshipDecision scholarshipDecision,
        StudyPlan studyPlan
) {
}

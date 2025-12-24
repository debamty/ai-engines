package com.example.aiengines.model;

import java.util.Map;

public record StudentProfile(
        String studentId,
        double averageGrade,
        double attendance,
        double familyIncome,
        Map<String, Double> subjectGrades
) {
}

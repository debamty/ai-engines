package com.example.aiengines.model;

import java.util.List;

public record StudyPlan(
        int durationWeeks,
        WeeklyPlan weeklyPlan
) {
    public record WeeklyPlan(
            List<String> week1,
            List<String> week2,
            List<String> week3,
            List<String> week4
    ) {
    }
}

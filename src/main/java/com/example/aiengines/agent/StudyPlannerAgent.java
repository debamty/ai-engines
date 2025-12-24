package com.example.aiengines.agent;

import com.example.aiengines.model.StudentProfile;
import com.example.aiengines.model.StudyPlan;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class StudyPlannerAgent {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public StudyPlannerAgent(ChatClient.Builder chatClientBuilder, ObjectMapper objectMapper) {
        this.chatClient = chatClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public StudyPlan generatePlan(StudentProfile studentProfile) {
        String subjectGradesJson = toJson(studentProfile.subjectGrades());
        String prompt = """
                You are a study planning assistant. Create a personalized 4-week study plan based on the subject-wise grades.
                Focus more effort on subjects with lower grades.
                Respond ONLY in valid JSON matching this schema:
                {
                  "durationWeeks": number,
                  "weeklyPlan": {
                    "week1": [string],
                    "week2": [string],
                    "week3": [string],
                    "week4": [string]
                  }
                }
                The durationWeeks must be 4.

                Subject grades (JSON):
                """ + subjectGradesJson;

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(StudyPlan.class);
    }

    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize subject grades", ex);
        }
    }
}

package com.example.aiengines.agent;

import com.example.aiengines.model.ScholarshipDecision;
import com.example.aiengines.model.StudentProfile;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ScholarshipEligibilityAgent {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public ScholarshipEligibilityAgent(ChatClient.Builder chatClientBuilder, ObjectMapper objectMapper) {
        this.chatClient = chatClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public ScholarshipDecision evaluate(StudentProfile studentProfile) {
        String studentJson = toJson(studentProfile);
        String prompt = """
                You are a scholarship eligibility evaluator.
                Apply the rules exactly as written. The LLM may decide eligibility but MUST be constrained by these rules:
                - Grade >= 85
                - Attendance >= 90
                - Income <= 300000

                Respond ONLY in valid JSON matching this schema:
                {
                  "scholarshipEligible": boolean,
                  "ruleChecks": {
                    "grade": boolean,
                    "attendance": boolean,
                    "income": boolean
                  },
                  "eligibilityReason": string
                }

                Student data (JSON):
                """ + studentJson;

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(ScholarshipDecision.class);
    }

    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize student data", ex);
        }
    }
}

package com.example.aiengines.controller;

import com.example.aiengines.agent.ScholarshipEligibilityAgent;
import com.example.aiengines.agent.StudyPlannerAgent;
import com.example.aiengines.model.ScholarshipDecision;
import com.example.aiengines.model.StudentEvaluationResponse;
import com.example.aiengines.model.StudentProfile;
import com.example.aiengines.model.StudyPlan;
import com.example.aiengines.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/students")
public class StudentEvaluationController {

    private final StudentRepository studentRepository;
    private final ScholarshipEligibilityAgent scholarshipEligibilityAgent;
    private final StudyPlannerAgent studyPlannerAgent;

    public StudentEvaluationController(StudentRepository studentRepository,
                                       ScholarshipEligibilityAgent scholarshipEligibilityAgent,
                                       StudyPlannerAgent studyPlannerAgent) {
        this.studentRepository = studentRepository;
        this.scholarshipEligibilityAgent = scholarshipEligibilityAgent;
        this.studyPlannerAgent = studyPlannerAgent;
    }

    @GetMapping("/{id}/evaluate")
    public StudentEvaluationResponse evaluateStudent(@PathVariable("id") String studentId) {
        StudentProfile student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        ScholarshipDecision decision = scholarshipEligibilityAgent.evaluate(student);
        StudyPlan studyPlan = decision.scholarshipEligible() ? studyPlannerAgent.generatePlan(student) : null;

        return new StudentEvaluationResponse(student, decision, studyPlan);
    }
}

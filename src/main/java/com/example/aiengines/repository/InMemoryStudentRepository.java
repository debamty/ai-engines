package com.example.aiengines.repository;

import com.example.aiengines.model.StudentProfile;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<String, StudentProfile> students;

    public InMemoryStudentRepository() {
        this.students = Map.of(
                "S-1001",
                new StudentProfile(
                        "S-1001",
                        92.5,
                        96.0,
                        210000,
                        Map.of(
                                "Mathematics", 94.0,
                                "Physics", 90.0,
                                "Literature", 89.0,
                                "Chemistry", 93.0
                        )
                ),
                "S-1002",
                new StudentProfile(
                        "S-1002",
                        78.0,
                        88.0,
                        320000,
                        Map.of(
                                "Mathematics", 75.0,
                                "Physics", 80.0,
                                "Literature", 82.0,
                                "Chemistry", 77.0
                        )
                )
        );
    }

    @Override
    public Optional<StudentProfile> findById(String studentId) {
        return Optional.ofNullable(students.get(studentId));
    }
}

package com.example.aiengines.repository;

import com.example.aiengines.model.StudentProfile;

import java.util.Optional;

public interface StudentRepository {
    Optional<StudentProfile> findById(String studentId);
}

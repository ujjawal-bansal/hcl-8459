package com.hcltraining.mokitobasics.repository;

import com.hcltraining.mokitobasics.entity.Student;

import java.util.Optional;

public interface StudentRepo {
    Student save(Student student);

    Optional<Student> existByEmail(String email);

    boolean existByUd(Long id);
}

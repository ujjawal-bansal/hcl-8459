package com.hcltraining.mokitobasics.service;

import com.hcltraining.mokitobasics.entity.Student;
import com.hcltraining.mokitobasics.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public Student save(Student student) {
        return studentRepo.save(student);
    }

    public Optional<Student> existByEmail(String email) {
        return studentRepo.existByEmail(email);
    }

    public boolean existByUd(Long id) {
        return studentRepo.existByUd(id);
    }
}

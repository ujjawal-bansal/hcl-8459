package com.hcltraining.mokitobasics;

import com.hcltraining.mokitobasics.entity.Student;
import com.hcltraining.mokitobasics.repository.StudentRepo;
import com.hcltraining.mokitobasics.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MokitobasicsApplicationTests {
    @Mock
    StudentRepo studentRepo;

    @InjectMocks
    StudentService studentService;

    @Test
    void contextLoads() {
    }

    @Test
    public void testAddEmp(){
        Student student = new Student("Ujjawal", 21);
        assertEquals("Ujjawal", student.getFirstName());
        assertEquals(21, student.getAge());
    }

    @Test
    public void saveStudent(){
        Student student = new Student("Ujjawal", 21);
        when(studentRepo.save(student)).thenReturn(student);

        Student savedStudent = studentService.save(student);

        assertEquals(student, savedStudent);
        verify(studentRepo).save(student);
    }
}

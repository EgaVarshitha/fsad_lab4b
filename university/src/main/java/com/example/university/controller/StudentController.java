package com.example.university.controller;


import org.springframework.web.bind.annotation.*;

import com.example.university.exception.StudentNotFoundException;
import com.example.university.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id != 1) {
            throw new StudentNotFoundException(
                "Student with ID " + id + " not found."
            );
        }

        return new Student(1, "John Doe", "Computer Science");
    }
}

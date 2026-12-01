package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student Name: Kavya, Department: CSE (Data Science), Course: B.Tech";
    }

    @GetMapping("/student/name")
    public String studentName() {
        return "Kavya";
    }

    @GetMapping("/student/department")
    public String department() {
        return "CSE (Data Science)";
    }
}
package ru.mtuci.lab1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    @GetMapping("/courses")
    public List<String> getCourses() {
        return List.of(
                "Разработка безопасного программного обеспечения",
                "Java Spring Boot",
                "GitHub Repository"
        );
    }
}
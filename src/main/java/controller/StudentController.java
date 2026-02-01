package com.education.education_api.controller;

import com.education.education_api.entity.StudentEntity;
import com.education.education_api.repo.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<StudentEntity> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public StudentEntity create(@RequestBody StudentEntity s) {
        return repo.save(s);
    }
}
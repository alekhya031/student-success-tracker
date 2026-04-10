package com.alekhya.tracker.controller;

import com.alekhya.tracker.dto.DashboardResponse;
import com.alekhya.tracker.service.StudentService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final StudentService studentService;

    public DashboardController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public DashboardResponse getDashboard() {
        return studentService.getDashboard();
    }
}

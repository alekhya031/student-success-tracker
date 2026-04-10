package com.alekhya.tracker.service;

import com.alekhya.tracker.dto.DashboardResponse;
import com.alekhya.tracker.model.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostConstruct
    public void loadSampleData() {
        students.add(new Student(idGenerator.getAndIncrement(), "Emma Johnson", "emma@example.com", "Computer Science", 91.0, 88.0, 84.0, 90.0, calculateRisk(91.0, 88.0, 84.0, 90.0)));
        students.add(new Student(idGenerator.getAndIncrement(), "Liam Carter", "liam@example.com", "Data Analytics", 62.0, 58.0, 60.0, 57.0, calculateRisk(62.0, 58.0, 60.0, 57.0)));
        students.add(new Student(idGenerator.getAndIncrement(), "Sophia Brown", "sophia@example.com", "Information Systems", 76.0, 72.0, 75.0, 74.0, calculateRisk(76.0, 72.0, 75.0, 74.0)));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student createStudent(Student student) {
        student.setId(idGenerator.getAndIncrement());
        student.setRiskLevel(calculateRisk(
                student.getAttendancePercentage(),
                student.getMathScore(),
                student.getScienceScore(),
                student.getEnglishScore()
        ));
        students.add(student);
        return student;
    }

    public void deleteStudent(Long id) {
        students.removeIf(student -> student.getId().equals(id));
    }

    public DashboardResponse getDashboard() {
        long totalStudents = students.size();
        long atRiskStudents = students.stream()
                .filter(student -> "HIGH".equals(student.getRiskLevel()))
                .count();

        double averageAttendance = students.stream()
                .mapToDouble(Student::getAttendancePercentage)
                .average()
                .orElse(0.0);

        double averageScore = students.stream()
                .mapToDouble(student -> (student.getMathScore() + student.getScienceScore() + student.getEnglishScore()) / 3.0)
                .average()
                .orElse(0.0);

        return new DashboardResponse(totalStudents, atRiskStudents, averageAttendance, averageScore);
    }

    private String calculateRisk(Double attendance, Double math, Double science, Double english) {
        double averageScore = (math + science + english) / 3.0;

        if (attendance < 65 || averageScore < 60) {
            return "HIGH";
        }
        if (attendance < 75 || averageScore < 70) {
            return "MEDIUM";
        }
        return "LOW";
    }
}

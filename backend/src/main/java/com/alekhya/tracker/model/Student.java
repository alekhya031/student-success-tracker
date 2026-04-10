package com.alekhya.tracker.model;

public class Student {
    private Long id;
    private String fullName;
    private String email;
    private String programName;
    private Double attendancePercentage;
    private Double mathScore;
    private Double scienceScore;
    private Double englishScore;
    private String riskLevel;

    public Student() {
    }

    public Student(Long id, String fullName, String email, String programName, Double attendancePercentage,
                   Double mathScore, Double scienceScore, Double englishScore, String riskLevel) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.programName = programName;
        this.attendancePercentage = attendancePercentage;
        this.mathScore = mathScore;
        this.scienceScore = scienceScore;
        this.englishScore = englishScore;
        this.riskLevel = riskLevel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public Double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(Double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }

    public Double getMathScore() {
        return mathScore;
    }

    public void setMathScore(Double mathScore) {
        this.mathScore = mathScore;
    }

    public Double getScienceScore() {
        return scienceScore;
    }

    public void setScienceScore(Double scienceScore) {
        this.scienceScore = scienceScore;
    }

    public Double getEnglishScore() {
        return englishScore;
    }

    public void setEnglishScore(Double englishScore) {
        this.englishScore = englishScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
}

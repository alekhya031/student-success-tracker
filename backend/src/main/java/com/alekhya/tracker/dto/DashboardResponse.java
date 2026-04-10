package com.alekhya.tracker.dto;

public class DashboardResponse {
    private long totalStudents;
    private long atRiskStudents;
    private double averageAttendance;
    private double averageScore;

    public DashboardResponse(long totalStudents, long atRiskStudents, double averageAttendance, double averageScore) {
        this.totalStudents = totalStudents;
        this.atRiskStudents = atRiskStudents;
        this.averageAttendance = averageAttendance;
        this.averageScore = averageScore;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public long getAtRiskStudents() {
        return atRiskStudents;
    }

    public double getAverageAttendance() {
        return averageAttendance;
    }

    public double getAverageScore() {
        return averageScore;
    }
}

package com.smartstudent.records.service;

import com.smartstudent.records.model.StudentRecord;

public class SmartAdvisorService {
    public String progressBand(StudentRecord record) {
        if (record == null) {
            return "No Record";
        }
        double average = record.averageScore();
        double attendance = record.getAttendance();
        if (average >= 75 && attendance >= 85) {
            return "Excellent";
        }
        if (average >= 60 && attendance >= 75) {
            return "Stable";
        }
        if (average >= 50 || attendance >= 65) {
            return "Needs Monitoring";
        }
        return "Urgent Support";
    }

    public String action(StudentRecord record) {
        String band = progressBand(record);
        if ("Excellent".equals(band)) {
            return "Recommend for leadership roles and enrichment activities.";
        }
        if ("Stable".equals(band)) {
            return "Maintain normal monitoring and encourage consistent revision.";
        }
        if ("Needs Monitoring".equals(band)) {
            return "Arrange subject support and check attendance weekly.";
        }
        if ("Urgent Support".equals(band)) {
            return "Invite guardian, prepare intervention plan, and track daily attendance.";
        }
        return "Select a record to view action.";
    }
}

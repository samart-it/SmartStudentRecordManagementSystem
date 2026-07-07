package com.smartstudent.records.formatter;

import com.smartstudent.records.model.StudentRecord;
import com.smartstudent.records.model.SubjectResult;
import com.smartstudent.records.service.SmartAdvisorService;

public class StudentSummaryFormatter {
    private final SmartAdvisorService advisorService = new SmartAdvisorService();

    public String format(StudentRecord record) {
        if (record == null) {
            return "Select a student record.";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("SMART STUDENT RECORD SUMMARY\n\n");
        builder.append("Record ID : ").append(record.getRecordId()).append("\n");
        builder.append("Name      : ").append(record.getName()).append("\n");
        builder.append("Contact   : ").append(record.getContact()).append("\n");
        builder.append("Programme : ").append(record.getProgramme()).append("\n");
        builder.append("Class     : ").append(record.getClassLevel()).append("\n");
        builder.append("Guardian  : ").append(record.getGuardianName()).append("\n");
        builder.append(String.format("Attendance: %.1f%%%n", record.getAttendance()));
        builder.append(String.format("Average   : %.1f%n", record.averageScore()));
        builder.append("Band      : ").append(advisorService.progressBand(record)).append("\n");
        builder.append("Action    : ").append(advisorService.action(record)).append("\n\n");
        builder.append(String.format("%-10s %-25s %7s %7s%n", "Code", "Subject", "Score", "Grade"));
        builder.append("------------------------------------------------------\n");
        for (SubjectResult result : record.getResults()) {
            builder.append(String.format("%-10s %-25s %7d %7s%n",
                    result.getSubjectCode(),
                    shorten(result.getSubjectName(), 25),
                    result.getScore(),
                    result.getGrade()));
        }
        return builder.toString();
    }

    private String shorten(String value, int max) {
        if (value.length() <= max) {
            return value;
        }
        return value.substring(0, max - 3) + "...";
    }
}

package com.smartstudent.records;

import com.smartstudent.records.model.StudentRecord;
import com.smartstudent.records.service.SmartAdvisorService;
import com.smartstudent.records.service.StudentStore;

public class TestHarness {
    public static void main(String[] args) {
        StudentStore store = new StudentStore();
        SmartAdvisorService advisor = new SmartAdvisorService();
        StudentRecord record = store.all().get(1);

        System.out.println("Student: " + record.getName());
        System.out.printf("Average: %.1f%n", record.averageScore());
        System.out.printf("Attendance: %.1f%%%n", record.getAttendance());
        System.out.println("Progress Band: " + advisor.progressBand(record));
        System.out.println("Action: " + advisor.action(record));
    }
}

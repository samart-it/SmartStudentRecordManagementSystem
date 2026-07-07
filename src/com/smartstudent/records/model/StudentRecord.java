package com.smartstudent.records.model;

import com.smartstudent.records.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentRecord extends Person {
    private String programme;
    private String classLevel;
    private String guardianName;
    private double attendance;
    private final List<SubjectResult> results = new ArrayList<>();

    public StudentRecord(String recordId, String name, String contact, String programme, String classLevel, String guardianName)
            throws InvalidInputException {
        super(recordId, name, contact);
        setProgramme(programme);
        setClassLevel(classLevel);
        setGuardianName(guardianName);
        this.attendance = 90.0;
    }

    @Override
    public String displayType() {
        return "Student Record";
    }

    public String getProgramme() {
        return programme;
    }

    public void setProgramme(String programme) throws InvalidInputException {
        if (programme == null || programme.trim().isEmpty()) {
            throw new InvalidInputException("Programme is required.");
        }
        this.programme = programme.trim();
    }

    public String getClassLevel() {
        return classLevel;
    }

    public void setClassLevel(String classLevel) throws InvalidInputException {
        if (classLevel == null || classLevel.trim().isEmpty()) {
            throw new InvalidInputException("Class level is required.");
        }
        this.classLevel = classLevel.trim();
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) throws InvalidInputException {
        if (guardianName == null || guardianName.trim().isEmpty()) {
            throw new InvalidInputException("Guardian name is required.");
        }
        this.guardianName = guardianName.trim();
    }

    public double getAttendance() {
        return attendance;
    }

    public void setAttendance(double attendance) throws InvalidInputException {
        if (attendance < 0 || attendance > 100) {
            throw new InvalidInputException("Attendance must be between 0 and 100.");
        }
        this.attendance = attendance;
    }

    public void addResult(SubjectResult result) throws InvalidInputException {
        if (result == null) {
            throw new InvalidInputException("Subject result is required.");
        }
        results.add(result);
    }

    public List<SubjectResult> getResults() {
        return Collections.unmodifiableList(results);
    }

    public double averageScore() {
        if (results.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (SubjectResult result : results) {
            total += result.getScore();
        }
        return total / (double) results.size();
    }

    @Override
    public String toString() {
        return getRecordId() + " - " + getName();
    }
}

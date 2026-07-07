package com.smartstudent.records.service;

import com.smartstudent.records.exception.InvalidInputException;
import com.smartstudent.records.model.StudentRecord;
import com.smartstudent.records.model.SubjectResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentStore {
    private final List<StudentRecord> records = new ArrayList<>();

    public StudentStore() {
        seed();
    }

    public List<StudentRecord> all() {
        return Collections.unmodifiableList(records);
    }

    public void add(StudentRecord record) throws InvalidInputException {
        if (record == null) {
            throw new InvalidInputException("Student record is required.");
        }
        if (find(record.getRecordId()).isPresent()) {
            throw new InvalidInputException("Record ID already exists.");
        }
        records.add(record);
    }

    public Optional<StudentRecord> find(String id) {
        if (id == null) {
            return Optional.empty();
        }
        return records.stream().filter(record -> record.getRecordId().equalsIgnoreCase(id.trim())).findFirst();
    }

    public boolean delete(String id) {
        return records.removeIf(record -> record.getRecordId().equalsIgnoreCase(id));
    }

    public List<StudentRecord> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return all();
        }
        String q = query.trim().toLowerCase();
        return records.stream()
                .filter(record -> record.getRecordId().toLowerCase().contains(q)
                        || record.getName().toLowerCase().contains(q)
                        || record.getProgramme().toLowerCase().contains(q)
                        || record.getClassLevel().toLowerCase().contains(q)
                        || record.getGuardianName().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    private void seed() {
        try {
            StudentRecord abena = new StudentRecord("SSRM001", "Abena Boateng", "0201112222", "Visual Arts", "SHS 2", "Mr. Boateng");
            abena.setAttendance(94);
            abena.addResult(new SubjectResult("ART201", "Graphic Design", 88));
            abena.addResult(new SubjectResult("ENG201", "English Language", 74));
            records.add(abena);

            StudentRecord daniel = new StudentRecord("SSRM002", "Daniel Owusu", "0203334444", "General Science", "SHS 1", "Mrs. Owusu");
            daniel.setAttendance(69);
            daniel.addResult(new SubjectResult("BIO101", "Biology", 54));
            daniel.addResult(new SubjectResult("MTH101", "Mathematics", 48));
            records.add(daniel);

            StudentRecord mariam = new StudentRecord("SSRM003", "Mariam Yakubu", "0205556666", "Business", "SHS 3", "Alhaji Yakubu");
            mariam.setAttendance(83);
            mariam.addResult(new SubjectResult("ACC301", "Financial Accounting", 72));
            mariam.addResult(new SubjectResult("ECO301", "Economics", 67));
            records.add(mariam);
        } catch (InvalidInputException ex) {
            throw new IllegalStateException("Could not create sample records.", ex);
        }
    }
}

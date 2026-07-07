package com.smartstudent.records.model;

import com.smartstudent.records.exception.InvalidInputException;

public abstract class Person {
    private final String recordId;
    private String name;
    private String contact;

    protected Person(String recordId, String name, String contact) throws InvalidInputException {
        if (recordId == null || recordId.trim().isEmpty()) {
            throw new InvalidInputException("Record ID is required.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name is required.");
        }
        this.recordId = recordId.trim().toUpperCase();
        this.name = name.trim();
        this.contact = contact == null ? "" : contact.trim();
    }

    public String getRecordId() {
        return recordId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name is required.");
        }
        this.name = name.trim();
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact == null ? "" : contact.trim();
    }

    public abstract String displayType();
}

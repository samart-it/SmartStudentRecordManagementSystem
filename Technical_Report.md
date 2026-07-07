# Technical Report

## Title

Smart Student Record Management System

**Project Type:** Java Swing Desktop Application  
**Course:** INF811D Object Oriented Programming  
**Submission Date:** July 2026

---

## Table of Contents

1. Title
2. Introduction
3. Problem Statement
4. Aim and Objectives
5. Scope of the System
6. System Requirements
7. System Design
8. Object Oriented Programming Concepts Applied
9. Implementation
10. Testing
11. User Guide
12. Challenges and Solutions
13. Conclusion
14. Recommendations
15. References

---

## 1. Title

The title of this project is **Smart Student Record Management System**. The system is a desktop application built with Java Swing to manage student records and provide smart academic support recommendations.

---

## 2. Introduction

Student record management is important in every school because administrators need quick access to student details, academic performance, attendance, guardian information, and support needs. When such records are managed manually, it can be difficult to search, update, and analyze student progress.

This project provides a simple desktop system for storing student records and analyzing the student's academic and attendance information. The system applies Object Oriented Programming principles and uses Java Swing to provide an interactive graphical interface.

---

## 3. Problem Statement

Manual student record systems can cause the following problems:

- Slow searching of student information.
- Difficulty updating student records.
- Poor monitoring of academic progress.
- Poor tracking of attendance.
- Lack of automatic support recommendation for weak students.
- Risk of losing or mixing student records.

The Smart Student Record Management System helps solve these problems by storing student records in one interface and generating a progress band and support action.

---

## 4. Aim and Objectives

### Aim

The aim of the project is to design and implement a Smart Student Record Management System using Java Swing and Object Oriented Programming.

### Objectives

1. Create a login interface for the record manager.
2. Add new student records.
3. Update existing student details.
4. Search student records by ID, name, programme, class, or guardian.
5. Delete unwanted student records.
6. Add subject scores for a student.
7. Calculate average score automatically.
8. Track attendance percentage.
9. Generate a progress band for each student.
10. Generate a support action for each student.
11. Save a student summary as a text file.

---

## 5. Scope of the System

The system covers:

- User login.
- Student record creation.
- Student record update.
- Student search.
- Student deletion.
- Subject result entry.
- Average score calculation.
- Attendance tracking.
- Progress band generation.
- Support action generation.
- Summary export.

The current version uses in-memory storage, so records are available during the running session. Future versions can include database storage.

---

## 6. System Requirements

### Hardware Requirements

- Computer capable of running Java.
- Minimum 2 GB RAM.
- Keyboard and mouse.

### Software Requirements

- Java Development Kit 17 or later.
- Windows operating system.
- PowerShell or Command Prompt.

### Development Tools

- Java programming language.
- Java Swing library.
- Git, if the project will be version controlled.

---

## 7. System Design

### 7.1 Package Structure

```text
src/com/smartstudent/records/
  Main.java
  TestHarness.java
  exception/
  formatter/
  gui/
  model/
  service/
```

### 7.2 Main Packages

| Package | Purpose |
|---|---|
| `model` | Contains `Person`, `StudentRecord`, and `SubjectResult`. |
| `service` | Contains login, student storage, and smart advice logic. |
| `formatter` | Formats selected student information into a readable summary. |
| `exception` | Contains validation exception class. |
| `gui` | Contains Swing screens and theme styling. |

### 7.3 System Flow

1. Manager opens the application.
2. Manager logs in.
3. Manager views the student table.
4. Manager adds, updates, searches, or deletes records.
5. Manager adds subject scores.
6. System calculates average score.
7. System checks attendance and academic progress.
8. System displays progress band and action.
9. Manager saves the summary if needed.

---

## 8. Object Oriented Programming Concepts Applied

### Encapsulation

Fields in classes are private and accessed through public methods. This protects student and subject data from uncontrolled modification.

### Inheritance

`StudentRecord` extends the abstract `Person` class. The parent class stores shared details such as record ID, name, and contact.

### Polymorphism

The abstract method `displayType()` is defined in `Person` and implemented by `StudentRecord`.

### Abstraction

The `Person` class is abstract. It defines common properties but is not directly instantiated.

### Exception Handling

`InvalidInputException` is used to handle invalid data such as blank names, invalid attendance, and invalid scores.

### Collections

`ArrayList` stores all student records and each student's subject results.

### Event Handling

Swing event listeners handle login, add, update, delete, search, add score, and save summary actions.

---

## 9. Implementation

| Class | Purpose |
|---|---|
| `Main` | Starts the application. |
| `MainFrame` | Provides login, table, form, and summary interface. |
| `AppTheme` | Defines colors, fonts, and button styles. |
| `Person` | Abstract base class for person details. |
| `StudentRecord` | Stores student profile and subject results. |
| `SubjectResult` | Stores subject code, subject name, score, and grade. |
| `StudentStore` | Stores, searches, finds, and deletes records. |
| `SmartAdvisorService` | Generates progress band and support action. |
| `StudentSummaryFormatter` | Builds a readable student summary. |

---

## 10. Testing

The project includes a `TestHarness` class and `test.bat`.

Run:

```powershell
.\test.bat
```

Expected output includes a student name, average, attendance, progress band, and support action.

---

## 11. User Guide

### Login

```text
Username: manager
Password: 2026
```

### Add a Student

1. Enter record ID, name, contact, programme, class, guardian, and attendance.
2. Click `Add`.

### Update a Student

1. Select a record from the table.
2. Edit the fields.
3. Click `Update`.

### Add a Score

1. Select a student.
2. Enter subject code, subject name, and score.
3. Click `Add Score`.

### Save Summary

1. Select a student.
2. Click `Save Summary`.
3. Choose the save location.

---

## 12. Challenges and Solutions

| Challenge | Solution |
|---|---|
| Organizing student data | Used model classes and a store service. |
| Avoiding invalid input | Added custom validation exception. |
| Showing smart behavior | Added `SmartAdvisorService`. |
| Making the interface easy | Used a simple dashboard layout with table, form, and summary. |
| Running on Windows | Added `run.bat` and `test.bat`. |

---

## 13. Conclusion

The Smart Student Record Management System provides a practical way to manage student records and generate support advice. It demonstrates how Object Oriented Programming can be applied to a real school management problem using Java Swing.

The project uses encapsulation, inheritance, polymorphism, abstraction, exception handling, collections, and event-driven programming.

---

## 14. Recommendations

Future improvements may include:

1. Adding database storage.
2. Adding PDF report export.
3. Adding teacher and administrator roles.
4. Adding charts for student performance.
5. Adding attendance history.
6. Adding SMS or email alerts to guardians.

---

## 15. References

1. Oracle Java Swing Documentation.
2. Oracle Java Platform Documentation.
3. INF811D Object Oriented Programming course materials.
4. Smart Student Record Management System project source code.

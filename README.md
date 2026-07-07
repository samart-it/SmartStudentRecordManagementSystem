# Smart Student Record Management System

Alternate Java Swing version for managing smart student records.

## Login

- Username: `manager`
- Password: `2026`

## Features

- Login screen with teal/orange visual theme
- Add, update, search, and delete student records
- Track programme, class, guardian, contact, and attendance
- Add subject scores
- Calculate average score
- Generate progress band: Excellent, Stable, Needs Monitoring, or Urgent Support
- Generate support action for each student
- Save student summary as a text file

## Run

```powershell
cd "C:\Users\Administrator\Desktop\smart student record management system"
.\run.bat
```

## Test

```powershell
.\test.bat
```

## Project Structure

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

## Notes

This is a separate version from the first student record system. It uses different sample students, a different package name, a different visual theme, and a different support-band logic.

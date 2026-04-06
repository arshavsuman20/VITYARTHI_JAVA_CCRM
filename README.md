# Campus Course & Records Manager (CCRM)

A **Java console-based application** designed to manage campus courses, students, enrollments, and academic records efficiently.

---

## Features

* Student Management (Add, Update, Deactivate)
* Course Management with search and filtering
* Enrollment System with credit limits
* Grade Recording and GPA Calculation
* CSV Import/Export functionality
* Backup system using Java NIO.2
* Custom Exception Handling

---

## Project Structure

```
├── cli/              # User interaction (CLI layer)
├── config/           # Configuration classes
├── domain/           # Core entities (Student, Course, etc.)
├── exception/        # Custom exceptions
├── io/               # File handling (CSV, Backup)
├── service/          # Business logic layer
├── screenshots/      # Application screenshots
├── CCRMMain.java     # Entry point
└── README.md
```

---

## Architecture

This project follows a **layered architecture**:

* **CLI Layer** → Handles user interaction
* **Service Layer** → Contains business logic
* **Domain Layer** → Represents core entities
* **IO Layer** → Manages file operations
* **Exception Layer** → Handles application errors

---

## Technologies Used

* Java SE 17
* OOP Principles
* Java NIO.2 (File Handling)
* Stream API
* CSV-based data storage

---

## How to Run

### 1. Compile the project

```
javac *.java cli/*.java service/*.java domain/*.java exception/*.java config/*.java io/*.java
```

### 2. Run the application

```
java CCRMMain
```

---

## Screenshots

### Menu Page

![Menu](screenshots/Menu Page.png)

### Manage Students

![Students](screenshots/Manage Students.png)

### Manage Courses

![Courses](screenshots/Manage Courses.png)

### Manage Enrollments

![Enrollments](screenshots/Manage Enrollments.png)

### Generate Reports

![Reports](screenshots/Generate Reports.png)

---

## Exception Handling

Custom exceptions implemented:

* `DuplicateEnrollmentException`
* `MaxCreditLimitExceededException`

These ensure robustness and prevent invalid operations.

---

## Future Enhancements

* GUI integration using Java Swing / JavaFX
* Database integration (MySQL / SQLite)
* Web-based version using Spring Boot
* Role-based authentication system

---

## Author

**Java Team**

---

## Notes

This project was developed as part of an academic submission and demonstrates:

* Strong OOP design
* Clean architecture
* Practical problem-solving

---

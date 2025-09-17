# Campus Course & Records Manager (CCRM)

A comprehensive Java console application for managing campus courses, students, enrollments, and grades.

## Features
- Student Management (add, update, deactivate)
- Course Management with search and filtering
- Enrollment system with credit limits
- Grade recording and GPA calculation
- CSV import/export functionality
- Backup system with NIO.2
- Comprehensive exception handling

## Java Evolution Timeline
- 1996: Java 1.0 released
- 2004: Java 5 (Generics, Enums, Annotations)
- 2014: Java 8 (Lambdas, Stream API, Date/Time API)
- 2021: Java 17 (LTS current version)

## Java Platform Comparison
| Platform | Purpose | Target Environment |
|----------|---------|-------------------|
| Java SE | Standard Edition | Desktop, server applications |
| Java EE | Enterprise Edition | Large-scale distributed systems |
| Java ME | Micro Edition | Embedded, mobile devices |

## Java Architecture
- **JDK**: Development Kit (compiler, tools)
- **JRE**: Runtime Environment (libraries, JVM)
- **JVM**: Virtual Machine (executes bytecode)

## Installation & Setup
1. Install JDK 17+ from [Oracle](https://www.oracle.com/java/technologies/downloads/)
2. Verify installation: `java -version`
3. Clone this repository
4. Compile: `javac -d bin src/edu/ccrm/**/*.java src/edu/ccrm/*.java`
5. Run: `java -ea -cp bin edu.ccrm.CCRMMain`

## Screenshots
1. Menu Page
2. Manage students
3. Manage Courses
4. Manage Enrollments
5. Generate Reports

## Technologies Used
- Java SE 17
- NIO.2 for file operations
- Stream API for data processing
- Date/Time API for timestamps
- OOP principles with design patterns

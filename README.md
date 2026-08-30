# LearnTrack – Student & Course Management System

## 1. Project Overview

LearnTrack is a Core Java console application for managing students, courses, and course enrollments.

The application demonstrates object-oriented programming, collections, custom exceptions, enums, validation, service/repository separation, and a menu-driven console interface.

## 2. Features

### Student Management
- Add a student
- View all students
- Find a student by ID
- Validate student name and email

### Course Management
- Add a course
- View all courses
- Activate a course
- Deactivate a course

### Enrollment Management
- Enroll a student in a course
- Prevent duplicate enrollments
- Prevent enrollment in an inactive course
- View all enrollments
- Complete an enrollment
- Cancel an enrollment

## 3. Project Structure

```text
src/
└── com/airtribe/learntrack/
    ├── Main.java
    ├── entity/
    │   ├── Person.java
    │   ├── Student.java
    │   ├── Course.java
    │   └── Enrollment.java
    ├── repository/
    │   ├── StudentRepository.java
    │   ├── CourseRepository.java
    │   └── EnrollmentRepository.java
    ├── service/
    │   ├── StudentService.java
    │   ├── CourseService.java
    │   └── EnrollmentService.java
    ├── exception/
    │   ├── EntityNotFoundException.java
    │   └── InvalidInputException.java
    ├── util/
    │   ├── IdGenerator.java
    │   └── InputValidator.java
    ├── constants/
    │   ├── MenuOptions.java
    │   └── AppConstants.java
    └── enums/
        └── EnrollmentStatus.java
```

## 4. Design Choices

- **Entity layer:** Represents the application's domain objects.
- **Repository layer:** Stores entities in memory using Java collections.
- **Service layer:** Contains business rules and validation.
- **Exception layer:** Uses custom exceptions for invalid input and missing entities.
- **Utility layer:** Provides reusable validation and ID-generation functionality.
- **Constants:** Keeps menu options and application messages centralized.
- **Enum:** `EnrollmentStatus` represents valid enrollment states.
- **Inheritance:** `Student` extends `Person`.
- **Encapsulation:** Entity fields are private and accessed through methods.
- **Collections:** `ArrayList`/`List` are used for in-memory storage.

## 5. Technologies

- Java
- IntelliJ IDEA
- Java Collections Framework
- Console input using `Scanner`

## 6. How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Configure a compatible JDK.
4. Open `Main.java`.
5. Run `Main.main()`.
6. Use the console menu to manage students, courses, and enrollments.

## 7. Example Workflow

```text
1. Add Student
2. Add Course
3. Enroll Student
4. View Enrollments
5. Complete or Cancel Enrollment
```

The application keeps data in memory, so data is reset when the program terminates.

## 8. Error Handling

The application handles:
- Missing student/course/enrollment IDs
- Invalid names and email addresses
- Invalid menu input
- Duplicate enrollments
- Enrollment into inactive courses

Custom exceptions used:
- `EntityNotFoundException`
- `InvalidInputException`

## 9. Testing

Manual test cases are documented in:

`TEST_CASES.md`

The test cases cover normal operations, validation, duplicate enrollment prevention, missing entities, course activation/deactivation, and enrollment status changes.

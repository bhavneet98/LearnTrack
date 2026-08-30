package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentService studentService;
    private static final CourseService courseService;
    private static final EnrollmentService enrollmentService;

    static {

        StudentRepository studentRepository =
                new StudentRepository();

        CourseRepository courseRepository =
                new CourseRepository();

        EnrollmentRepository enrollmentRepository =
                new EnrollmentRepository();

        studentService =
                new StudentService(studentRepository);

        courseService =
                new CourseService(courseRepository);

        enrollmentService =
                new EnrollmentService(
                        enrollmentRepository,
                        studentRepository,
                        courseRepository
                );
    }

    public static void main(String[] args) {

        boolean running = true;

        System.out.println("====================================");
        System.out.println("          LEARNTRACK");
        System.out.println(" Student & Course Management System");
        System.out.println("====================================");

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;

                    case MenuOptions.VIEW_STUDENTS:
                        viewStudents();
                        break;

                    case MenuOptions.FIND_STUDENT:
                        findStudent();
                        break;

                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;

                    case MenuOptions.VIEW_COURSES:
                        viewCourses();
                        break;

                    case MenuOptions.ACTIVATE_COURSE:
                        activateCourse();
                        break;

                    case MenuOptions.DEACTIVATE_COURSE:
                        deactivateCourse();
                        break;

                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;

                    case MenuOptions.VIEW_ENROLLMENTS:
                        viewEnrollments();
                        break;

                    case MenuOptions.COMPLETE_ENROLLMENT:
                        completeEnrollment();
                        break;

                    case MenuOptions.CANCEL_ENROLLMENT:
                        cancelEnrollment();
                        break;

                    case MenuOptions.EXIT:
                        running = false;
                        System.out.println("Thank you for using LearnTrack.");
                        break;

                    default:
                        System.out.println("Invalid menu option.");

                }

            } catch (EntityNotFoundException e) {

                System.out.println("ERROR: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println();
        System.out.println("====================================");
        System.out.println("              MENU");
        System.out.println("====================================");

        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Find Student");

        System.out.println("4. Add Course");
        System.out.println("5. View Courses");
        System.out.println("6. Activate Course");
        System.out.println("7. Deactivate Course");

        System.out.println("8. Enroll Student");
        System.out.println("9. View Enrollments");
        System.out.println("10. Complete Enrollment");
        System.out.println("11. Cancel Enrollment");

        System.out.println("0. Exit");

        System.out.println("====================================");
    }

    private static void addStudent() {

        System.out.println();
        System.out.println("--- Add Student ---");

        String name = readString("Enter student name: ");

        if (!InputValidator.isValidName(name)) {
            throw new EntityNotFoundException("Invalid student name.");
        }

        String email = readString("Enter student email: ");

        if (!InputValidator.isValidEmail(email)) {
            throw new EntityNotFoundException("Invalid email address.");
        }

        String course = readString("Enter specialization: ");

        if (!InputValidator.isValidName(course)) {
            throw new EntityNotFoundException("Invalid specialization.");
        }

        int id = IdGenerator.generateStudentId();

        Student student = new Student(
                id,
                name,
                email,
                course
        );

        studentService.addStudent(student);

        System.out.println(
                "Student created successfully. ID: " + id
        );
    }

    private static void viewStudents() {

        System.out.println();
        System.out.println("--- Students ---");

        if (studentService.getAllStudents().isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : studentService.getAllStudents()) {

            System.out.println(
                    "ID: " + student.getId()
                            + " | Name: " + student.getName()
                            + " | Email: " + student.getEmail()
            );
        }
    }

    private static void findStudent() {

        int id = readInt("Enter student ID: ");

        Student student = studentService.getStudentById(id);

        System.out.println();
        System.out.println("Student found:");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());
    }

    private static void addCourse() {

        System.out.println();
        System.out.println("--- Add Course ---");

        String name = readString("Enter course name: ");

        if (!InputValidator.isValidName(name)) {
            throw new EntityNotFoundException("Invalid course name.");
        }

        String description =
                readString("Enter course description: ");

        if (!InputValidator.isValidName(description)) {
            throw new EntityNotFoundException(
                    "Invalid course description."
            );
        }

        int id = IdGenerator.generateCourseId();

        Course course = new Course(
                id,
                name,
                description
        );

        courseService.addCourse(course);

        System.out.println(
                "Course created successfully. ID: " + id
        );
    }

    private static void viewCourses() {

        System.out.println();
        System.out.println("--- Courses ---");

        if (courseService.getAllCourses().isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courseService.getAllCourses()) {

            System.out.println(
                    "ID: " + course.getId()
                            + " | Name: " + course.getName()
                            + " | Active: " + course.isActive()
            );
        }
    }

    private static void activateCourse() {

        int id = readInt("Enter course ID: ");

        courseService.activateCourse(id);

        System.out.println("Course activated successfully.");
    }

    private static void deactivateCourse() {

        int id = readInt("Enter course ID: ");

        courseService.deactivateCourse(id);

        System.out.println("Course deactivated successfully.");
    }

    private static void enrollStudent() {

        System.out.println();
        System.out.println("--- Enroll Student ---");

        int studentId =
                readInt("Enter student ID: ");

        int courseId =
                readInt("Enter course ID : ");

        int enrollmentId =
                IdGenerator.generateEnrollmentId();

        enrollmentService.enrollStudent(
                enrollmentId,
                studentId,
                courseId
        );

        System.out.println(
                "Enrollment created successfully. ID: "
                        + enrollmentId
        );
    }

    private static void viewEnrollments() {

        System.out.println();
        System.out.println("--- Enrollments ---");

        if (enrollmentService.getAllEnrollments().isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        for (Enrollment enrollment :
                enrollmentService.getAllEnrollments()) {

            System.out.println(
                    "ID: " + enrollment.getId()
                            + " | Student ID: "
                            + enrollment.getStudentId()
                            + " | Course ID: "
                            + enrollment.getCourseId()
                            + " | Status: "
                            + enrollment.getStatus()
            );
        }
    }

    private static void completeEnrollment() {

        int id =
                readInt("Enter enrollment ID: ");

        enrollmentService.completeEnrollment(id);

        System.out.println(
                "Enrollment completed successfully."
        );
    }

    private static void cancelEnrollment() {

        int id =
                readInt("Enter enrollment ID: ");

        enrollmentService.cancelEnrollment(id);

        System.out.println(
                "Enrollment cancelled successfully."
        );
    }

    private static int readInt(String message) {

        System.out.print(message);

        while (!scanner.hasNextInt()) {

            System.out.println(
                    "Please enter a valid number."
            );

            scanner.next();

            System.out.print(message);
        }

        int value = scanner.nextInt();

        scanner.nextLine();

        return value;
    }

    private static String readString(String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }
}
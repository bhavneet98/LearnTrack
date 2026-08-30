package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;

import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository;
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository) {

        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // Enroll a student in a course
    public void enrollStudent(
            int enrollmentId,
            int studentId,
            int courseId) {

        // Check if student exists
        Student student = studentRepository.findById(studentId);

        if (student == null) {
            throw new EntityNotFoundException(
                    "Student with ID " + studentId + " not found."
            );
        }

        // Check if course exists
        Course course = courseRepository.findById(courseId);

        if (course == null) {
            throw new EntityNotFoundException(
                    "Course with ID " + courseId + " not found."
            );
        }

        // Check if course is active
        if (!course.isActive()) {
            throw new EntityNotFoundException(
                    "Course with ID " + courseId + " is not active."
            );
        }

        // Check for duplicate enrollment
        for (Enrollment enrollment :
                enrollmentRepository.findAll()) {

            if (enrollment.getStudentId() == studentId
                    && enrollment.getCourseId() == courseId) {

                throw new EntityNotFoundException(
                        "Student is already enrolled in this course."
                );
            }
        }

        // Create new enrollment
        Enrollment enrollment = new Enrollment(
                enrollmentId,
                studentId,
                courseId
        );

        // Save enrollment
        enrollmentRepository.save(enrollment);
    }

    // Get all enrollments
    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository.findAll();
    }

    // Get enrollment by ID
    public Enrollment getEnrollmentById(int id) {

        Enrollment enrollment =
                enrollmentRepository.findById(id);

        if (enrollment == null) {
            throw new EntityNotFoundException(
                    "Enrollment with ID " + id + " not found."
            );
        }

        return enrollment;
    }

    // Complete enrollment
    public void completeEnrollment(int id) {

        Enrollment enrollment = getEnrollmentById(id);

        enrollment.complete();
    }

    // Cancel enrollment
    public void cancelEnrollment(int id) {

        Enrollment enrollment = getEnrollmentById(id);

        enrollment.cancel();
    }
}

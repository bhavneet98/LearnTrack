package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentId = 1;
    private static int courseId = 101;
    private static int enrollmentId = 1001;

    public static int generateStudentId() {
        return studentId++;
    }

    public static int generateCourseId() {
        return courseId++;
    }

    public static int generateEnrollmentId() {
        return enrollmentId++;
    }
}

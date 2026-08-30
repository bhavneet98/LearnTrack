package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;

import java.util.List;

public class CourseService {

    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void addCourse(Course course) {
        courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(int id) {
        Course course = courseRepository.findById(id);

        if (course == null) {
            throw new EntityNotFoundException(
                    "Course with ID " + id + " not found."
            );
        }

        return course;
    }

    public void deactivateCourse(int id) {

        Course course = courseRepository.findById(id);

        if (course != null) {
            course.deactivate();
        }
    }

    public void activateCourse(int id) {

        Course course = courseRepository.findById(id);

        if (course != null) {
            course.activate();
        }
    }
}

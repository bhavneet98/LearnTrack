package com.airtribe.learntrack.entity;

public class Student extends Person {

    private String course;

    public Student(int id, String name, String email, String course) {
        super(id, name, email);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }
}

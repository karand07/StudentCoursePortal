package com.model;

public class Course {

    private int courseId;
    private String courseName;
    private String faculty;
    private int credits;
    public Course() {
    }

    public Course(int courseId, String courseName, String faculty, int credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.faculty = faculty;
        this.credits = credits;
    }

    public Course(String courseName, String faculty, int credits) {
        this.courseName = courseName;
        this.faculty = faculty;
        this.credits = credits;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Course [courseId=" + courseId + ", courseName=" + courseName + "]";
    }
}
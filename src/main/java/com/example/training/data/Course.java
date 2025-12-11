package com.example.training.data;

public class Course {

    private long id;
    private String courseName;
    private String authorName;
    //Constructor
    //Getters
    //To string


    public Course(long id, String courseName, String authorName) {
        this.id = id;
        this.courseName = courseName;
        this.authorName = authorName;
    }

    public long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getAuthorName() {
        return authorName;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", authorName='" + authorName + '\'' +
                '}';
    }
}

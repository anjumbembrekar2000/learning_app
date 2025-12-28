package com.example.mycakestore.activities.LearnigAPP.LearningModel;

public class Course {
    private String courseName;
    private String type;
    private String link;
    private String description;
    private int courseImage;

    public Course(String courseName, int courseImage,String type,String link,String description) {
        this.courseName = courseName;
        this.courseImage = courseImage;
        this.type = type;
        this.link = link;
        this.description = description;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCourseImage() {
        return courseImage;
    }
    public String getype() {
        return type;
    }
    public String getLink() {
        return link;
    }
    public String getDescription() {
        return description;
    }
}

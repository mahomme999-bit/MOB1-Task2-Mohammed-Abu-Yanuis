package com.example.courseslistapp;

public class Topic {
    private String title;
    private int courseCount;
    private int imageResId;

    public Topic(String title, int courseCount, int imageResId) {
        this.title = title;
        this.courseCount = courseCount;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public int getImageResId() {
        return imageResId;
    }
}

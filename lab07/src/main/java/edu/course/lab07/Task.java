package edu.course.lab07;

public class Task {
    private final String id;
    private final String title;
    private final String category;
    private final String status;
    private final int hours;

    public Task(String id, String title, String category, String status, int hours) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.status = status;
        this.hours = hours;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }
    public int getHours() { return hours; }
}
package com.lmspos.lms.repository.dto;

import java.time.LocalDate;

public class Announcement {
    public int id;
    public int courseId;
    public int instructorId;
    public String title;
    public String message;
    public LocalDate date = LocalDate.now();

    public Announcement(int id, int courseId, int instructorId, String title, String message) {
        this.id = id;
        this.courseId = courseId;
        this.instructorId = instructorId;
        this.title = title;
        this.message = message;
    }
}

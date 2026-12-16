package com.lmspos.lms.repository.dto;

import java.time.LocalDate;

public class Assignment {
    public int id;
    public int courseId;
    public String title;
    public String description;
    public int maxMarks;
    public LocalDate deadline;

    public Assignment(int id, int courseId, String title, String description, int maxMarks, LocalDate deadline) {
        this.id = id;
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.maxMarks = maxMarks;
        this.deadline = deadline;
    }
}

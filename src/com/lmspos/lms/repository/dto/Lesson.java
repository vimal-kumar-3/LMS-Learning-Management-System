package com.lmspos.lms.repository.dto;

public class Lesson {
    public int id;
    public String title;
    public String link;
    public String notes;

    public Lesson(int id, String title, String link, String notes) {
        this.id = id;
        this.title = title;
        this.link = link;
        this.notes = notes;
    }
}

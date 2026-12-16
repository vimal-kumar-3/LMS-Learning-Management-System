package com.lmspos.lms.repository.dto;

import java.util.ArrayList;
import java.util.List;

public class Chapter {
    public int id;
    public String title;
    public List<Lesson> lessons = new ArrayList<>();

    public Chapter(int id, String title) {
        this.id = id;
        this.title = title;
    }
}

package com.lmspos.lms.repository.dto;

import java.util.ArrayList;
import java.util.List;

public class Quiz {
    public int id;
    public int courseId;
    public String title;
    public int passPercent;
    public List<Question> questions = new ArrayList<>();

    public Quiz(int id, int courseId, String title, int passPercent) {
        this.id = id;
        this.courseId = courseId;
        this.title = title;
        this.passPercent = passPercent;
    }
}

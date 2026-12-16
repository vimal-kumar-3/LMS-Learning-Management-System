package com.lmspos.lms.repository.dto;

import java.util.List;

public class Question {
    public String text;
    public List<String> options;
    public int correct; // index of the right option, starting from 0

    public Question(String text, List<String> options, int correct) {
        this.text = text;
        this.options = options;
        this.correct = correct;
    }
}

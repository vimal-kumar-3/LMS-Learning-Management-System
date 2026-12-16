package com.lmspos.lms.repository.dto;

import java.time.LocalDateTime;

public class QuizAttempt {
    public int id;
    public int quizId;
    public int studentId;
    public int score;
    public int total;
    public int percent;
    public boolean passed;
    public LocalDateTime time = LocalDateTime.now();

    public QuizAttempt(int id, int quizId, int studentId, int score, int total, int percent, boolean passed) {
        this.id = id;
        this.quizId = quizId;
        this.studentId = studentId;
        this.score = score;
        this.total = total;
        this.percent = percent;
        this.passed = passed;
    }
}

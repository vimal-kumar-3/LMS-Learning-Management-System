package com.lmspos.lms.repository.dto;

import java.time.LocalDateTime;

public class Submission {
    public int id;
    public int assignmentId;
    public int studentId;
    public String text;
    public LocalDateTime submittedAt = LocalDateTime.now();
    public int marks = -1; // -1 means not graded yet
    public String feedback = "";

    public Submission(int id, int assignmentId, int studentId, String text) {
        this.id = id;
        this.assignmentId = assignmentId;
        this.studentId = studentId;
        this.text = text;
    }

    public boolean graded() { return marks >= 0; }
}

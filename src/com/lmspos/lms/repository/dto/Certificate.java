package com.lmspos.lms.repository.dto;

import java.time.LocalDate;

public class Certificate {
    public String id;
    public int studentId;
    public int courseId;
    public LocalDate issuedOn = LocalDate.now();

    public Certificate(String id, int studentId, int courseId) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
    }
}

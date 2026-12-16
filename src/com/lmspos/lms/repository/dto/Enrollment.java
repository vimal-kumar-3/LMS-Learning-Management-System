package com.lmspos.lms.repository.dto;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Enrollment {
    public int id;
    public int studentId;
    public int courseId;
    public LocalDate date = LocalDate.now();
    public Set<Integer> completedLessons = new HashSet<>();

    public Enrollment(int id, int studentId, int courseId) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
    }
}

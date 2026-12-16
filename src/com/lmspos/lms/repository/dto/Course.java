package com.lmspos.lms.repository.dto;

import java.util.ArrayList;
import java.util.List;

public class Course {
    public static final String DRAFT = "DRAFT";
    public static final String PENDING = "PENDING";
    public static final String PUBLISHED = "PUBLISHED";
    public static final String REJECTED = "REJECTED";

    public int id;
    public String title;
    public String description;
    public double price;
    public int categoryId;
    public int instructorId;
    public String status = DRAFT;
    public List<Chapter> chapters = new ArrayList<>();

    public Course(int id, String title, String description, double price, int categoryId, int instructorId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.instructorId = instructorId;
    }
}

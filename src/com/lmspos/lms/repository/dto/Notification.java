package com.lmspos.lms.repository.dto;

import java.time.LocalDateTime;

public class Notification {
    public int id;
    public int userId;
    public String message;
    public boolean read = false;
    public LocalDateTime time = LocalDateTime.now();

    public Notification(int id, int userId, String message) {
        this.id = id;
        this.userId = userId;
        this.message = message;
    }
}

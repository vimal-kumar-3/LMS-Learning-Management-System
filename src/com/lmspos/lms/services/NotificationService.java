package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Enrollment;
import com.lmspos.lms.repository.dto.Notification;
import com.lmspos.lms.repository.dto.User;
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final LMSDB db = LMSDB.getInstance();

    public void notify(int userId, String message) {
        db.getNotifications().add(new Notification(db.nextId("notification"), userId, message));
    }

    public void notifyAdmins(String message) {
        for (User user : db.getUsers()) {
            if (user.role.equals(User.ADMIN)) notify(user.id, message);
        }
    }

    public void notifyCourseStudents(Course course, String message) {
        for (Enrollment e : db.getEnrollments()) {
            if (e.courseId == course.id) notify(e.studentId, message);
        }
    }

    public List<Notification> forUser(int userId) {
        List<Notification> list = new ArrayList<>();
        for (Notification n : db.getNotifications()) {
            if (n.userId == userId) list.add(n);
        }
        return list;
    }

    public int unreadCount(int userId) {
        int count = 0;
        for (Notification n : forUser(userId)) if (!n.read) count++;
        return count;
    }

    public void markAllRead(int userId) {
        for (Notification n : forUser(userId)) n.read = true;
    }

    public String greeting(User user) {
        return user.name + " (" + user.role + ") | Unread notifications: " + unreadCount(user.id);
    }
}

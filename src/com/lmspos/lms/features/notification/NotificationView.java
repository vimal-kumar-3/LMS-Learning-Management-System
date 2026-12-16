package com.lmspos.lms.features.notification;

import com.lmspos.lms.repository.dto.Notification;
import com.lmspos.lms.util.Session;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class NotificationView {
    private final NotificationModel model = new NotificationModel();

    public void display() {
        int userId = Session.get().id;
        List<Notification> list = model.list(userId);
        System.out.println("\n===== NOTIFICATIONS =====");
        if (list.isEmpty()) System.out.println("No notifications.");
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");
        for (int i = list.size() - 1; i >= 0; i--) {
            Notification n = list.get(i);
            System.out.println((n.read ? "   " : "[NEW] ") + n.time.format(format) + " - " + n.message);
        }
        model.markAllRead(userId);
    }
}

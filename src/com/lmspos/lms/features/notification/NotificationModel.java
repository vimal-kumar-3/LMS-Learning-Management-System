package com.lmspos.lms.features.notification;

import com.lmspos.lms.repository.dto.Notification;
import com.lmspos.lms.services.NotificationService;
import java.util.List;

public class NotificationModel {
    private final NotificationService service = new NotificationService();

    public List<Notification> list(int userId) { return service.forUser(userId); }
    public void markAllRead(int userId) { service.markAllRead(userId); }
}

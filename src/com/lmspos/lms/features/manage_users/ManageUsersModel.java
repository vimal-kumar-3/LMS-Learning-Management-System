package com.lmspos.lms.features.manage_users;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.AuthService;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.EnrollmentService;
import com.lmspos.lms.services.NotificationService;
import java.util.List;

public class ManageUsersModel {
    private final AuthService authService = new AuthService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final NotificationService notifications = new NotificationService();
    private final String role;

    public ManageUsersModel(String role) { this.role = role; }

    public List<User> list() { return authService.byRole(role); }

    public User find(int id) {
        User user = authService.findById(id);
        return user != null && user.role.equals(role) ? user : null;
    }

    public void printList() {
        List<User> users = list();
        System.out.println("\n--- " + role + "S ---");
        if (users.isEmpty()) System.out.println("No users found.");
        else System.out.printf("%-4s %-20s %-28s %s%n", "ID", "Name", "Email", "Status");
        for (User u : users) System.out.printf("%-4d %-20s %-28s %s%n", u.id, u.name, u.email, u.statusText());
    }

    public String toggleActive(User user) {
        if (!user.approved) return "This instructor is not approved yet. Approve or reject first.";
        user.active = !user.active;
        return user.name + (user.active ? " is now active." : " is now deactivated.");
    }

    public String approve(User user) {
        if (user.approved) return "Already approved.";
        user.approved = true;
        user.rejected = false;
        user.active = true;
        notifications.notify(user.id, "Your instructor account was approved. You can now create courses.");
        return user.name + " approved.";
    }

    public String reject(User user) {
        if (user.approved) return "This instructor is already approved. Deactivate the account instead.";
        user.rejected = true;
        return user.name + " rejected.";
    }

    public String details(User user) {
        StringBuilder text = new StringBuilder("\n===== " + user.name + " =====");
        text.append("\nEmail  : ").append(user.email).append("\nStatus : ").append(user.statusText());
        text.append("\nBio    : ").append(user.bio.isEmpty() ? "-" : user.bio);
        if (user.role.equals(User.STUDENT)) {
            text.append("\nEnrolled courses: ").append(enrollmentService.forStudent(user.id).size());
        } else {
            List<Course> courses = courseService.byInstructor(user.id);
            text.append("\nCourses created: ").append(courses.size());
            for (Course c : courses) text.append("\n  - ").append(c.title).append(" [").append(c.status).append("]");
        }
        return text.toString();
    }
}

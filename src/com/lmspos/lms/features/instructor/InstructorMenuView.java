package com.lmspos.lms.features.instructor;

import com.lmspos.lms.features.course_management.CourseManagementView;
import com.lmspos.lms.features.content_management.ContentManagementView;
import com.lmspos.lms.features.assessment.AssessmentView;
import com.lmspos.lms.features.notification.NotificationView;
import com.lmspos.lms.features.profile.ProfileView;
import com.lmspos.lms.repository.dto.Announcement;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.NotificationService;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class InstructorMenuView {
    private final InstructorMenuModel model = new InstructorMenuModel();
    private final NotificationService notifications = new NotificationService();

    public void display() {
        while (true) {
            User me = Session.get();
            System.out.println("\n===== INSTRUCTOR MENU =====\n" + notifications.greeting(me));
            System.out.println("1. My Courses\n2. Course Content (Chapters & Lessons)\n3. Quizzes & Assignments\n4. Announcements\n5. My Students\n6. Reports\n7. My Profile\n8. Notifications\n0. Logout");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: new CourseManagementView().display(); break;
                case 2: new ContentManagementView().display(); break;
                case 3: new AssessmentView().display(); break;
                case 4: announcements(me); break;
                case 5: students(me); break;
                case 6: model.printReport(me); break;
                case 7: new ProfileView().display(); break;
                case 8: new NotificationView().display(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void students(User me) {
        Course course = model.pick(model.myCourses(me), "Course ID");
        if (course != null) model.printStudents(course);
    }

    private void announcements(User me) {
        Course course = model.pick(model.myCourses(me), "Course ID");
        if (course == null) return;
        while (true) {
            System.out.println("\n===== ANNOUNCEMENTS: " + course.title + " =====\n1. Post Announcement\n2. View Announcements\n0. Back");
            int choice = InputHelper.readInt("Enter your choice: ");
            if (choice == 0) return;
            if (choice == 1) {
                String title = InputHelper.readText("Title: ");
                String message = InputHelper.readText("Message: ");
                System.out.println(model.postAnnouncement(me, course, title, message));
            } else if (choice == 2) {
                if (model.announcementsOf(course).isEmpty()) System.out.println("No announcements yet.");
                for (Announcement a : model.announcementsOf(course))
                    System.out.println(a.date + " | " + a.title + "\n    " + a.message);
            } else System.out.println("Invalid choice!");
        }
    }
}

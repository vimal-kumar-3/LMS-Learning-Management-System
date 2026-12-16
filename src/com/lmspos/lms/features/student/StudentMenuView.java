package com.lmspos.lms.features.student;

import com.lmspos.lms.features.browse_courses.BrowseCoursesView;
import com.lmspos.lms.features.learning.LearningView;
import com.lmspos.lms.features.student_assessment.StudentAssessmentView;
import com.lmspos.lms.features.notification.NotificationView;
import com.lmspos.lms.features.profile.ProfileView;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.NotificationService;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class StudentMenuView {
    private final StudentMenuModel model = new StudentMenuModel();
    private final NotificationService notifications = new NotificationService();

    public void display() {
        while (true) {
            User me = Session.get();
            System.out.println("\n===== STUDENT MENU =====\n" + notifications.greeting(me));
            System.out.println("1. Browse & Enroll in Courses\n2. My Courses (Learn)\n3. Quizzes & Assignments\n4. My Performance\n5. Certificates\n6. Announcements\n7. My Profile\n8. Notifications\n0. Logout");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: new BrowseCoursesView().display(); break;
                case 2: new LearningView().display(); break;
                case 3: new StudentAssessmentView().display(); break;
                case 4: model.printPerformance(me); break;
                case 5: certificates(me); break;
                case 6: model.printAnnouncements(me); break;
                case 7: new ProfileView().display(); break;
                case 8: new NotificationView().display(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void certificates(User me) {
        while (true) {
            System.out.println("\n===== CERTIFICATES =====\n1. Claim Certificate for a Completed Course\n2. My Certificates\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1:
                    Course course = model.pick(model.enrolledAll(me), "Course ID");
                    if (course != null) System.out.println(model.claimCertificate(me, course));
                    break;
                case 2: model.printCertificates(me); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}

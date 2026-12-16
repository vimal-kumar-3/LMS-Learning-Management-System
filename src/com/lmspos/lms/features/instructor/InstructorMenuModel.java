package com.lmspos.lms.features.instructor;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.services.*;
import java.util.ArrayList;
import java.util.List;

public class InstructorMenuModel {
    private final LMSDB db = LMSDB.getInstance();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final ProgressService progressService = new ProgressService();
    private final ReportService reportService = new ReportService();
    private final NotificationService notifications = new NotificationService();
    private final AuthService authService = new AuthService();

    public List<Course> myCourses(User instructor) { return courseService.byInstructor(instructor.id); }
    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }
    public void printReport(User instructor) { reportService.printInstructorReport(instructor); }

    public void printStudents(Course course) {
        List<Enrollment> list = enrollmentService.forCourse(course.id);
        System.out.println("\n--- Students in " + course.title + " ---");
        if (list.isEmpty()) {
            System.out.println("No students enrolled yet.");
            return;
        }
        System.out.printf("%-20s %-10s %-8s %-12s %s%n", "Student", "Lessons", "Quizzes", "Assignments", "Complete");
        for (Enrollment e : list) {
            System.out.printf("%-20s %-10s %-8s %-12s %s%n", authService.nameOf(e.studentId),
                    progressService.completedLessons(e) + "/" + progressService.totalLessons(e),
                    progressService.percentText(progressService.quizAverage(e.studentId, course.id)),
                    progressService.percentText(progressService.assignmentAverage(e.studentId, course.id)),
                    progressService.isComplete(e) ? "Yes" : "No");
        }
    }

    public String postAnnouncement(User instructor, Course course, String title, String message) {
        db.getAnnouncements().add(new Announcement(db.nextId("announcement"), course.id, instructor.id, title, message));
        notifications.notifyCourseStudents(course, "Announcement in " + course.title + ": " + title);
        return "Announcement posted. Enrolled students were notified.";
    }

    public List<Announcement> announcementsOf(Course course) {
        List<Announcement> list = new ArrayList<>();
        for (Announcement a : db.getAnnouncements()) {
            if (a.courseId == course.id) list.add(a);
        }
        return list;
    }
}

package com.lmspos.lms.features.student;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.services.*;
import java.util.ArrayList;
import java.util.List;

public class StudentMenuModel {
    private final LMSDB db = LMSDB.getInstance();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final ProgressService progressService = new ProgressService();
    private final CertificateService certificateService = new CertificateService();

    /** Courses the student is enrolled in that are currently published (open for learning). */
    public List<Course> enrolledCourses(User student) {
        List<Course> list = new ArrayList<>();
        for (Enrollment e : enrollmentService.forStudent(student.id)) {
            Course course = courseService.findCourse(e.courseId);
            if (course != null && course.status.equals(Course.PUBLISHED)) list.add(course);
        }
        return list;
    }

    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }

    public void printPerformance(User student) {
        List<Enrollment> list = enrollmentService.forStudent(student.id);
        System.out.println("\n===== MY PERFORMANCE =====");
        if (list.isEmpty()) System.out.println("You are not enrolled in any course yet.");
        for (Enrollment e : list) {
            Course course = courseService.findCourse(e.courseId);
            if (course == null) continue;
            Certificate cert = certificateService.findFor(student.id, course.id);
            System.out.println("\n" + course.title);
            System.out.println("  Lessons completed  : " + progressService.completedLessons(e) + "/" + progressService.totalLessons(e)
                    + " (" + progressService.lessonPercent(e) + "%)");
            System.out.println("  Quiz average       : " + progressService.percentText(progressService.quizAverage(student.id, course.id)));
            System.out.println("  Assignment average : " + progressService.percentText(progressService.assignmentAverage(student.id, course.id)));
            System.out.println("  Overall performance: " + progressService.overall(e) + "%");
            System.out.println("  Course status      : " + (progressService.isComplete(e) ? "COMPLETED" : "In progress")
                    + (cert != null ? " | Certificate: " + cert.id : ""));
        }
    }

    // ---------- certificates ----------
    public List<Course> enrolledAll(User student) {
        List<Course> list = new ArrayList<>();
        for (Enrollment e : enrollmentService.forStudent(student.id)) {
            Course course = courseService.findCourse(e.courseId);
            if (course != null) list.add(course);
        }
        return list;
    }

    public String claimCertificate(User student, Course course) { return certificateService.issue(student, course); }

    public void printCertificates(User student) {
        List<Certificate> list = certificateService.forStudent(student.id);
        System.out.println("\n===== MY CERTIFICATES =====");
        if (list.isEmpty()) System.out.println("You have no certificates yet. Complete a course and claim one.");
        for (Certificate cert : list) certificateService.print(cert);
    }

    // ---------- announcements ----------
    public void printAnnouncements(User student) {
        System.out.println("\n===== ANNOUNCEMENTS =====");
        boolean any = false;
        for (Course course : enrolledAll(student)) {
            for (Announcement a : db.getAnnouncements()) {
                if (a.courseId == course.id) {
                    any = true;
                    System.out.println("[" + course.title + "] " + a.date + " - " + a.title + "\n    " + a.message);
                }
            }
        }
        if (!any) System.out.println("No announcements.");
    }
}

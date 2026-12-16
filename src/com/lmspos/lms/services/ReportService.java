package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Enrollment;
import com.lmspos.lms.repository.dto.User;

public class ReportService {
    private final LMSDB db = LMSDB.getInstance();
    private final AuthService authService = new AuthService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final ProgressService progressService = new ProgressService();

    public String adminReport() {
        int pendingInstructors = 0;
        for (User u : authService.byRole(User.INSTRUCTOR)) if (!u.approved && !u.rejected) pendingInstructors++;
        return "\n===== SYSTEM REPORT ====="
                + "\nTotal students     : " + authService.byRole(User.STUDENT).size()
                + "\nTotal instructors  : " + authService.byRole(User.INSTRUCTOR).size() + " (waiting approval: " + pendingInstructors + ")"
                + "\nTotal courses      : " + db.getCourses().size()
                + " (published: " + courseService.byStatus(Course.PUBLISHED).size()
                + ", pending: " + courseService.byStatus(Course.PENDING).size()
                + ", draft: " + courseService.byStatus(Course.DRAFT).size()
                + ", rejected: " + courseService.byStatus(Course.REJECTED).size() + ")"
                + "\nTotal enrollments  : " + db.getEnrollments().size()
                + "\nQuiz attempts      : " + db.getAttempts().size()
                + "\nCertificates issued: " + db.getCertificates().size();
    }

    public void printInstructorReport(User instructor) {
        System.out.println("\n===== MY COURSE REPORT =====");
        boolean any = false;
        for (Course course : courseService.byInstructor(instructor.id)) {
            any = true;
            int students = 0, progressSum = 0, completed = 0;
            for (Enrollment e : enrollmentService.forCourse(course.id)) {
                students++;
                progressSum += progressService.lessonPercent(e);
                if (progressService.isComplete(e)) completed++;
            }
            System.out.printf("%-26s [%s] Students: %d | Avg progress: %d%% | Completed: %d%n",
                    course.title, course.status, students, students == 0 ? 0 : progressSum / students, completed);
        }
        if (!any) System.out.println("You have no courses yet.");
    }
}

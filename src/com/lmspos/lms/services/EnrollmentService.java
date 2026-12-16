package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Enrollment;
import com.lmspos.lms.repository.dto.Lesson;
import com.lmspos.lms.repository.dto.User;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private final LMSDB db = LMSDB.getInstance();
    private final NotificationService notifications = new NotificationService();

    public Enrollment find(int studentId, int courseId) {
        for (Enrollment e : db.getEnrollments()) {
            if (e.studentId == studentId && e.courseId == courseId) return e;
        }
        return null;
    }

    public List<Enrollment> forStudent(int studentId) {
        List<Enrollment> list = new ArrayList<>();
        for (Enrollment e : db.getEnrollments()) {
            if (e.studentId == studentId) list.add(e);
        }
        return list;
    }

    public List<Enrollment> forCourse(int courseId) {
        List<Enrollment> list = new ArrayList<>();
        for (Enrollment e : db.getEnrollments()) {
            if (e.courseId == courseId) list.add(e);
        }
        return list;
    }

    public String enroll(User student, Course course) {
        if (!course.status.equals(Course.PUBLISHED)) return "This course is not available for enrollment.";
        if (find(student.id, course.id) != null) return "You are already enrolled in this course.";
        db.getEnrollments().add(new Enrollment(db.nextId("enrollment"), student.id, course.id));
        notifications.notify(course.instructorId, student.name + " enrolled in your course: " + course.title);
        return "Enrolled successfully in " + course.title + "! (Enrollment is free for now.)";
    }

    /** Returns true if the lesson was newly marked complete. */
    public boolean markComplete(Enrollment enrollment, Lesson lesson) {
        return enrollment.completedLessons.add(lesson.id);
    }
}

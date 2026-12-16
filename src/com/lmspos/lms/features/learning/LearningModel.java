package com.lmspos.lms.features.learning;

import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.EnrollmentService;
import com.lmspos.lms.services.ProgressService;

public class LearningModel {
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final ProgressService progressService = new ProgressService();

    public Enrollment enrollmentOf(User student, Course course) { return enrollmentService.find(student.id, course.id); }
    public Lesson findLesson(Course course, int id) { return courseService.findLesson(course, id); }

    public void printLessons(Course course, Enrollment enrollment) {
        System.out.println("\n--- " + course.title + " ---");
        if (course.chapters.isEmpty()) System.out.println("No lessons yet.");
        int number = 1;
        for (Chapter chapter : course.chapters) {
            System.out.println("Chapter " + number++ + ": " + chapter.title);
            for (Lesson lesson : chapter.lessons)
                System.out.println("   " + (enrollment.completedLessons.contains(lesson.id) ? "[x] " : "[ ] ")
                        + "Lesson " + lesson.id + ": " + lesson.title);
        }
        System.out.println("Progress: " + progressService.completedLessons(enrollment) + "/" + progressService.totalLessons(enrollment)
                + " lessons (" + progressService.lessonPercent(enrollment) + "%)");
    }

    public void openLesson(Lesson lesson) {
        System.out.println("\n===== " + lesson.title + " =====");
        System.out.println("Material link: " + lesson.link);
        if (!lesson.notes.isEmpty()) System.out.println("Notes        : " + lesson.notes);
    }

    public String markComplete(Enrollment enrollment, Lesson lesson) {
        return enrollmentService.markComplete(enrollment, lesson)
                ? "Lesson marked complete. Progress: " + progressService.lessonPercent(enrollment) + "%"
                : "This lesson was already completed.";
    }

    public String progressSummary(Enrollment enrollment) {
        return progressService.lessonPercent(enrollment) + "% (" + progressService.completedLessons(enrollment)
                + "/" + progressService.totalLessons(enrollment) + " lessons)";
    }

    public java.util.List<String> pending(Enrollment enrollment) { return progressService.pending(enrollment); }
}

package com.lmspos.lms.features.learning;

import com.lmspos.lms.features.student.StudentMenuModel;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Enrollment;
import com.lmspos.lms.repository.dto.Lesson;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;
import java.util.List;

public class LearningView {
    private final LearningModel model = new LearningModel();
    private final StudentMenuModel menuModel = new StudentMenuModel();

    public void display() {
        List<Course> courses = menuModel.enrolledCourses(Session.get());
        if (courses.isEmpty()) {
            System.out.println("You are not enrolled in any available course. Use 'Browse & Enroll' first.");
            return;
        }
        System.out.println("\n--- My Courses ---");
        for (Course c : courses)
            System.out.println(c.id + ". " + c.title + " - " + model.progressSummary(model.enrollmentOf(Session.get(), c)));
        int id = InputHelper.readInt("Course ID to open (0 = cancel): ");
        for (Course course : courses) {
            if (course.id == id) {
                learn(course, model.enrollmentOf(Session.get(), course));
                return;
            }
        }
        if (id != 0) System.out.println("Course not found.");
    }

    private void learn(Course course, Enrollment enrollment) {
        while (true) {
            System.out.println("\n===== LEARNING: " + course.title + " =====\n1. View Lessons\n2. Open a Lesson\n3. Mark Lesson Complete\n4. Track Progress\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: model.printLessons(course, enrollment); break;
                case 2: open(course, enrollment); break;
                case 3: complete(course, enrollment); break;
                case 4: progress(enrollment); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Lesson pickLesson(Course course, Enrollment enrollment) {
        model.printLessons(course, enrollment);
        Lesson lesson = model.findLesson(course, InputHelper.readInt("Lesson id (0 = cancel): "));
        if (lesson == null) System.out.println("Lesson not found.");
        return lesson;
    }

    private void open(Course course, Enrollment enrollment) {
        Lesson lesson = pickLesson(course, enrollment);
        if (lesson != null) model.openLesson(lesson);
    }

    private void complete(Course course, Enrollment enrollment) {
        Lesson lesson = pickLesson(course, enrollment);
        if (lesson != null) System.out.println(model.markComplete(enrollment, lesson));
    }

    private void progress(Enrollment enrollment) {
        System.out.println("\nLesson progress: " + model.progressSummary(enrollment));
        List<String> pending = model.pending(enrollment);
        if (pending.isEmpty()) System.out.println("Course requirements are complete! You can claim your certificate.");
        else {
            System.out.println("To complete this course:");
            for (String item : pending) System.out.println("  - " + item);
        }
    }
}

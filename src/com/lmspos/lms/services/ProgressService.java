package com.lmspos.lms.services;

import com.lmspos.lms.repository.dto.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Progress, performance and the course completion rule.
 * A course is COMPLETE when: every lesson is done, every quiz is passed
 * and every assignment is graded with at least 40%.
 */
public class ProgressService {
    public static final int ASSIGNMENT_PASS_PERCENT = 40;

    private final CourseService courseService = new CourseService();
    private final QuizService quizService = new QuizService();
    private final AssignmentService assignmentService = new AssignmentService();

    public int totalLessons(Enrollment e) {
        Course course = courseService.findCourse(e.courseId);
        return course == null ? 0 : courseService.allLessons(course).size();
    }

    public int completedLessons(Enrollment e) {
        Course course = courseService.findCourse(e.courseId);
        if (course == null) return 0;
        int count = 0;
        for (Lesson lesson : courseService.allLessons(course)) {
            if (e.completedLessons.contains(lesson.id)) count++;
        }
        return count;
    }

    public int lessonPercent(Enrollment e) {
        int total = totalLessons(e);
        return total == 0 ? 0 : completedLessons(e) * 100 / total;
    }

    /** Average of the best quiz percentages, or -1 when no quiz was attempted. */
    public int quizAverage(int studentId, int courseId) {
        int sum = 0, count = 0;
        for (Quiz quiz : quizService.forCourse(courseId)) {
            int best = quizService.bestPercent(studentId, quiz.id);
            if (best >= 0) {
                sum += best;
                count++;
            }
        }
        return count == 0 ? -1 : sum / count;
    }

    /** Average percentage of graded assignments, or -1 when none are graded. */
    public int assignmentAverage(int studentId, int courseId) {
        int sum = 0, count = 0;
        for (Assignment a : assignmentService.forCourse(courseId)) {
            Submission s = assignmentService.submissionOf(studentId, a.id);
            if (s != null && s.graded()) {
                sum += s.marks * 100 / a.maxMarks;
                count++;
            }
        }
        return count == 0 ? -1 : sum / count;
    }

    /** Overall performance: average of lesson progress, quiz average and assignment average. */
    public int overall(Enrollment e) {
        int sum = lessonPercent(e), count = 1;
        int quiz = quizAverage(e.studentId, e.courseId);
        int assignment = assignmentAverage(e.studentId, e.courseId);
        if (quiz >= 0) { sum += quiz; count++; }
        if (assignment >= 0) { sum += assignment; count++; }
        return sum / count;
    }

    /** What is still missing before the course counts as complete. Empty list = complete. */
    public List<String> pending(Enrollment e) {
        List<String> missing = new ArrayList<>();
        int total = totalLessons(e);
        if (total == 0) missing.add("The course has no lessons yet");
        else if (completedLessons(e) < total) missing.add((total - completedLessons(e)) + " lesson(s) not completed");
        for (Quiz quiz : quizService.forCourse(e.courseId)) {
            if (quizService.bestPercent(e.studentId, quiz.id) < quiz.passPercent)
                missing.add("Pass quiz '" + quiz.title + "' (need " + quiz.passPercent + "%)");
        }
        for (Assignment a : assignmentService.forCourse(e.courseId)) {
            Submission s = assignmentService.submissionOf(e.studentId, a.id);
            if (s == null) missing.add("Submit assignment '" + a.title + "'");
            else if (!s.graded()) missing.add("Assignment '" + a.title + "' is waiting for grading");
            else if (s.marks * 100 / a.maxMarks < ASSIGNMENT_PASS_PERCENT)
                missing.add("Assignment '" + a.title + "' needs at least " + ASSIGNMENT_PASS_PERCENT + "%");
        }
        return missing;
    }

    public boolean isComplete(Enrollment e) { return pending(e).isEmpty(); }

    public String percentText(int value) { return value < 0 ? "-" : value + "%"; }
}

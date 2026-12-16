package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.Assignment;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Submission;
import com.lmspos.lms.repository.dto.User;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AssignmentService {
    private final LMSDB db = LMSDB.getInstance();
    private final NotificationService notifications = new NotificationService();
    private final CourseService courseService = new CourseService();

    public Assignment create(Course course, String title, String description, int maxMarks, LocalDate deadline) {
        Assignment assignment = new Assignment(db.nextId("assignment"), course.id, title, description, maxMarks, deadline);
        db.getAssignments().add(assignment);
        notifications.notifyCourseStudents(course, "New assignment in " + course.title + ": " + title
                + " (deadline " + deadline + ")");
        return assignment;
    }

    public Assignment find(int id) {
        for (Assignment a : db.getAssignments()) {
            if (a.id == id) return a;
        }
        return null;
    }

    public List<Assignment> forCourse(int courseId) {
        List<Assignment> list = new ArrayList<>();
        for (Assignment a : db.getAssignments()) {
            if (a.courseId == courseId) list.add(a);
        }
        return list;
    }

    public Submission submissionOf(int studentId, int assignmentId) {
        for (Submission s : db.getSubmissions()) {
            if (s.studentId == studentId && s.assignmentId == assignmentId) return s;
        }
        return null;
    }

    public List<Submission> submissionsFor(int assignmentId) {
        List<Submission> list = new ArrayList<>();
        for (Submission s : db.getSubmissions()) {
            if (s.assignmentId == assignmentId) list.add(s);
        }
        return list;
    }

    public String submit(Assignment assignment, User student, String text) {
        if (LocalDate.now().isAfter(assignment.deadline)) return "The deadline (" + assignment.deadline + ") has passed.";
        Submission existing = submissionOf(student.id, assignment.id);
        Course course = courseService.findCourse(assignment.courseId);
        if (existing != null) {
            if (existing.graded()) return "Your submission is already graded, so it cannot be changed.";
            existing.text = text;
            existing.submittedAt = LocalDateTime.now();
            return "Submission updated.";
        }
        db.getSubmissions().add(new Submission(db.nextId("submission"), assignment.id, student.id, text));
        if (course != null) notifications.notify(course.instructorId, student.name + " submitted: " + assignment.title);
        return "Assignment submitted.";
    }

    public String grade(Assignment assignment, Submission submission, int marks, String feedback) {
        if (marks < 0 || marks > assignment.maxMarks) return "Marks must be from 0 to " + assignment.maxMarks + ".";
        submission.marks = marks;
        submission.feedback = feedback;
        notifications.notify(submission.studentId, "Your assignment '" + assignment.title + "' was graded: "
                + marks + "/" + assignment.maxMarks);
        return "Graded.";
    }
}

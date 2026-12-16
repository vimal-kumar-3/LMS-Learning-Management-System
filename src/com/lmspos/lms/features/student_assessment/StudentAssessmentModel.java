package com.lmspos.lms.features.student_assessment;

import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.services.AssignmentService;
import com.lmspos.lms.services.QuizService;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class StudentAssessmentModel {
    private final QuizService quizService = new QuizService();
    private final AssignmentService assignmentService = new AssignmentService();

    // ---------- quizzes ----------
    public List<Quiz> quizzes(Course course) { return quizService.forCourse(course.id); }

    public Quiz findQuiz(Course course, int id) {
        Quiz quiz = quizService.find(id);
        return quiz != null && quiz.courseId == course.id ? quiz : null;
    }

    public void printQuizzes(User student, Course course) {
        System.out.println("\n--- Quizzes ---");
        if (quizzes(course).isEmpty()) System.out.println("No quizzes in this course.");
        for (Quiz q : quizzes(course)) {
            int best = quizService.bestPercent(student.id, q.id);
            System.out.println(q.id + ". " + q.title + " | Questions: " + q.questions.size() + " | Pass mark: " + q.passPercent
                    + "% | Best score: " + (best < 0 ? "not attempted" : best + "%"));
        }
    }

    public QuizAttempt evaluate(Quiz quiz, User student, List<Integer> answers) { return quizService.evaluate(quiz, student, answers); }

    public void printAttempts(User student, Quiz quiz) {
        System.out.println("\n--- My attempts: " + quiz.title + " ---");
        List<QuizAttempt> list = quizService.attemptsOfStudent(student.id, quiz.id);
        if (list.isEmpty()) System.out.println("No attempts yet.");
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");
        int number = 1;
        for (QuizAttempt a : list)
            System.out.println("Attempt " + number++ + ": " + a.score + "/" + a.total + " (" + a.percent + "%) "
                    + (a.passed ? "PASSED" : "FAILED") + " - " + a.time.format(format));
    }

    // ---------- assignments ----------
    public List<Assignment> assignments(Course course) { return assignmentService.forCourse(course.id); }

    public Assignment findAssignment(Course course, int id) {
        Assignment a = assignmentService.find(id);
        return a != null && a.courseId == course.id ? a : null;
    }

    public void printAssignments(User student, Course course) {
        System.out.println("\n--- Assignments ---");
        if (assignments(course).isEmpty()) System.out.println("No assignments in this course.");
        for (Assignment a : assignments(course)) {
            Submission s = assignmentService.submissionOf(student.id, a.id);
            String status = s == null ? "Not submitted" : s.graded() ? "Graded " + s.marks + "/" + a.maxMarks : "Submitted (waiting for grade)";
            System.out.println(a.id + ". " + a.title + " | Max marks: " + a.maxMarks + " | Deadline: " + a.deadline + " | " + status);
        }
    }

    public void printAssignment(Assignment a) {
        System.out.println("\n" + a.title + " (deadline " + a.deadline + ", " + a.maxMarks + " marks)\n" + a.description);
    }

    public String submit(Assignment assignment, User student, String text) { return assignmentService.submit(assignment, student, text); }

    public void printGrade(User student, Assignment a) {
        Submission s = assignmentService.submissionOf(student.id, a.id);
        if (s == null) System.out.println("You have not submitted this assignment.");
        else if (!s.graded()) System.out.println("Submitted. Your instructor has not graded it yet.");
        else System.out.println("Marks: " + s.marks + "/" + a.maxMarks + "\nFeedback: " + (s.feedback.isEmpty() ? "-" : s.feedback));
    }
}

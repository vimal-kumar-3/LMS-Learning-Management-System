package com.lmspos.lms.features.assessment;

import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.services.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AssessmentModel {
    private final CourseService courseService = new CourseService();
    private final QuizService quizService = new QuizService();
    private final AssignmentService assignmentService = new AssignmentService();
    private final AuthService authService = new AuthService();
    private final NotificationService notifications = new NotificationService();

    public List<Course> myCourses(User me) { return courseService.byInstructor(me.id); }
    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }

    // ---------- quizzes ----------
    public List<Quiz> quizzes(Course course) { return quizService.forCourse(course.id); }

    public Quiz createQuiz(Course course, String title, int passPercent) {
        return quizService.create(course.id, title, passPercent);
    }

    public Quiz findQuiz(Course course, int id) {
        Quiz quiz = quizService.find(id);
        return quiz != null && quiz.courseId == course.id ? quiz : null;
    }

    public void printQuizzes(Course course) {
        System.out.println("\n--- Quizzes ---");
        if (quizzes(course).isEmpty()) System.out.println("No quizzes yet.");
        for (Quiz q : quizzes(course))
            System.out.println(q.id + ". " + q.title + " | Questions: " + q.questions.size() + " | Pass mark: " + q.passPercent + "%");
    }

    public void addQuestion(Quiz quiz, String text, List<String> options, int correct) {
        quiz.questions.add(new Question(text, options, correct));
    }

    public void printAttempts(Quiz quiz) {
        List<QuizAttempt> list = quizService.attemptsOfQuiz(quiz.id);
        System.out.println("\n--- Attempts: " + quiz.title + " ---");
        if (list.isEmpty()) {
            System.out.println("No attempts yet.");
            return;
        }
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMM HH:mm");
        for (QuizAttempt a : list)
            System.out.printf("%-20s %d/%d (%d%%) %-7s %s%n", authService.nameOf(a.studentId), a.score, a.total,
                    a.percent, a.passed ? "PASSED" : "FAILED", a.time.format(format));
    }

    // ---------- assignments ----------
    public List<Assignment> assignments(Course course) { return assignmentService.forCourse(course.id); }

    public Assignment findAssignment(Course course, int id) {
        Assignment a = assignmentService.find(id);
        return a != null && a.courseId == course.id ? a : null;
    }

    public void createAssignment(Course course, String title, String description, int maxMarks, LocalDate deadline) {
        assignmentService.create(course, title, description, maxMarks, deadline);
    }

    public void printAssignments(Course course) {
        System.out.println("\n--- Assignments ---");
        if (assignments(course).isEmpty()) System.out.println("No assignments yet.");
        for (Assignment a : assignments(course))
            System.out.println(a.id + ". " + a.title + " | Max marks: " + a.maxMarks + " | Deadline: " + a.deadline
                    + " | Submissions: " + assignmentService.submissionsFor(a.id).size());
    }

    public List<Submission> submissions(Assignment assignment) { return assignmentService.submissionsFor(assignment.id); }

    public void printSubmissions(Assignment assignment) {
        System.out.println("\n--- Submissions: " + assignment.title + " ---");
        if (submissions(assignment).isEmpty()) System.out.println("No submissions yet.");
        for (Submission s : submissions(assignment))
            System.out.println(s.id + ". " + authService.nameOf(s.studentId) + " | "
                    + (s.graded() ? "Graded " + s.marks + "/" + assignment.maxMarks : "Not graded"));
    }

    public Submission findSubmission(Assignment assignment, int id) {
        for (Submission s : submissions(assignment)) {
            if (s.id == id) return s;
        }
        return null;
    }

    public String studentName(Submission s) { return authService.nameOf(s.studentId); }

    public String grade(Assignment assignment, Submission submission, int marks, String feedback) {
        return assignmentService.grade(assignment, submission, marks, feedback);
    }
}

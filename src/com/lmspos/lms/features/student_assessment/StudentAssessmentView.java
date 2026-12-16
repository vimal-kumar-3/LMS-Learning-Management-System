package com.lmspos.lms.features.student_assessment;

import com.lmspos.lms.features.student.StudentMenuModel;
import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;
import java.util.ArrayList;
import java.util.List;

public class StudentAssessmentView {
    private final StudentAssessmentModel model = new StudentAssessmentModel();
    private final StudentMenuModel menuModel = new StudentMenuModel();

    public void display() {
        User me = Session.get();
        Course course = menuModel.pick(menuModel.enrolledCourses(me), "Course ID");
        if (course == null) return;
        while (true) {
            System.out.println("\n===== QUIZZES & ASSIGNMENTS: " + course.title + " =====\n1. Take a Quiz\n2. My Quiz Attempts\n3. View Assignments\n4. Submit / Update Assignment\n5. View Assignment Grade & Feedback\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: takeQuiz(me, course); break;
                case 2: attempts(me, course); break;
                case 3: model.printAssignments(me, course); break;
                case 4: submit(me, course); break;
                case 5: grade(me, course); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Quiz pickQuiz(User me, Course course) {
        model.printQuizzes(me, course);
        if (model.quizzes(course).isEmpty()) return null;
        Quiz quiz = model.findQuiz(course, InputHelper.readInt("Quiz number (0 = cancel): "));
        if (quiz == null) System.out.println("Quiz not found.");
        return quiz;
    }

    private Assignment pickAssignment(User me, Course course) {
        model.printAssignments(me, course);
        if (model.assignments(course).isEmpty()) return null;
        Assignment a = model.findAssignment(course, InputHelper.readInt("Assignment number (0 = cancel): "));
        if (a == null) System.out.println("Assignment not found.");
        return a;
    }

    private void takeQuiz(User me, Course course) {
        Quiz quiz = pickQuiz(me, course);
        if (quiz == null) return;
        if (quiz.questions.isEmpty()) {
            System.out.println("This quiz has no questions yet.");
            return;
        }
        System.out.println("\n===== " + quiz.title + " =====");
        List<Integer> answers = new ArrayList<>();
        int number = 1;
        for (Question q : quiz.questions) {
            System.out.println("\nQ" + number++ + ". " + q.text);
            for (int i = 0; i < q.options.size(); i++) System.out.println("   " + (i + 1) + ". " + q.options.get(i));
            answers.add(InputHelper.readInt("Your answer (1-" + q.options.size() + "): ", 1, q.options.size()) - 1);
        }
        QuizAttempt result = model.evaluate(quiz, me, answers);
        System.out.println("\nScore: " + result.score + "/" + result.total + " (" + result.percent + "%) - "
                + (result.passed ? "PASSED" : "FAILED (pass mark " + quiz.passPercent + "%). You can try again."));
    }

    private void attempts(User me, Course course) {
        Quiz quiz = pickQuiz(me, course);
        if (quiz != null) model.printAttempts(me, quiz);
    }

    private void submit(User me, Course course) {
        Assignment assignment = pickAssignment(me, course);
        if (assignment == null) return;
        model.printAssignment(assignment);
        String text = InputHelper.readText("Your answer / work: ");
        System.out.println(model.submit(assignment, me, text));
    }

    private void grade(User me, Course course) {
        Assignment assignment = pickAssignment(me, course);
        if (assignment != null) model.printGrade(me, assignment);
    }
}

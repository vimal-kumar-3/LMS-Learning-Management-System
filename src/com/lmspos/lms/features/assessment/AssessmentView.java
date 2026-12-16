package com.lmspos.lms.features.assessment;

import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AssessmentView {
    private final AssessmentModel model = new AssessmentModel();

    public void display() {
        Course course = model.pick(model.myCourses(Session.get()), "Course ID");
        if (course == null) return;
        while (true) {
            System.out.println("\n===== QUIZZES & ASSIGNMENTS: " + course.title + " =====\n1. Create Quiz\n2. Add Question to Quiz\n3. List Quizzes\n4. View Quiz Attempts\n5. Create Assignment\n6. List Assignments\n7. View Submissions & Grade\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: createQuiz(course); break;
                case 2: addQuestion(course); break;
                case 3: model.printQuizzes(course); break;
                case 4: attempts(course); break;
                case 5: createAssignment(course); break;
                case 6: model.printAssignments(course); break;
                case 7: grade(course); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Quiz pickQuiz(Course course) {
        model.printQuizzes(course);
        if (model.quizzes(course).isEmpty()) return null;
        Quiz quiz = model.findQuiz(course, InputHelper.readInt("Quiz number: "));
        if (quiz == null) System.out.println("Quiz not found.");
        return quiz;
    }

    private Assignment pickAssignment(Course course) {
        model.printAssignments(course);
        if (model.assignments(course).isEmpty()) return null;
        Assignment assignment = model.findAssignment(course, InputHelper.readInt("Assignment number: "));
        if (assignment == null) System.out.println("Assignment not found.");
        return assignment;
    }

    private void createQuiz(Course course) {
        String title = InputHelper.readText("Quiz title: ");
        int pass = InputHelper.readInt("Pass mark in % (1-100): ", 1, 100);
        Quiz quiz = model.createQuiz(course, title, pass);
        System.out.println("Quiz created (number " + quiz.id + "). Now add questions.");
        while (InputHelper.readYesNo("Add a question now?")) addQuestionTo(quiz);
    }

    private void addQuestion(Course course) {
        Quiz quiz = pickQuiz(course);
        if (quiz != null) addQuestionTo(quiz);
    }

    private void addQuestionTo(Quiz quiz) {
        String text = InputHelper.readText("Question: ");
        int count = InputHelper.readInt("Number of options (2-5): ", 2, 5);
        List<String> options = new ArrayList<>();
        for (int i = 1; i <= count; i++) options.add(InputHelper.readText("Option " + i + ": "));
        int correct = InputHelper.readInt("Correct option number (1-" + count + "): ", 1, count);
        model.addQuestion(quiz, text, options, correct - 1);
        System.out.println("Question added. Quiz now has " + quiz.questions.size() + " question(s).");
    }

    private void attempts(Course course) {
        Quiz quiz = pickQuiz(course);
        if (quiz != null) model.printAttempts(quiz);
    }

    private void createAssignment(Course course) {
        String title = InputHelper.readText("Assignment title: ");
        String description = InputHelper.readText("Description / instructions: ");
        int maxMarks = InputHelper.readInt("Maximum marks (1-1000): ", 1, 1000);
        LocalDate deadline = InputHelper.readDate("Submission deadline");
        if (deadline.isBefore(LocalDate.now())) {
            System.out.println("The deadline cannot be in the past.");
            return;
        }
        model.createAssignment(course, title, description, maxMarks, deadline);
        System.out.println("Assignment created. Enrolled students were notified.");
    }

    private void grade(Course course) {
        Assignment assignment = pickAssignment(course);
        if (assignment == null) return;
        model.printSubmissions(assignment);
        if (model.submissions(assignment).isEmpty()) return;
        Submission submission = model.findSubmission(assignment, InputHelper.readInt("Submission number (0 = cancel): "));
        if (submission == null) return;
        System.out.println("\nStudent: " + model.studentName(submission) + "\nAnswer : " + submission.text);
        int marks = InputHelper.readInt("Marks (0-" + assignment.maxMarks + "): ");
        String feedback = InputHelper.readOptional("Feedback (optional): ");
        System.out.println(model.grade(assignment, submission, marks, feedback));
    }
}

package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.Quiz;
import com.lmspos.lms.repository.dto.QuizAttempt;
import com.lmspos.lms.repository.dto.User;
import java.util.ArrayList;
import java.util.List;

public class QuizService {
    private final LMSDB db = LMSDB.getInstance();

    public Quiz create(int courseId, String title, int passPercent) {
        Quiz quiz = new Quiz(db.nextId("quiz"), courseId, title, passPercent);
        db.getQuizzes().add(quiz);
        return quiz;
    }

    public Quiz find(int id) {
        for (Quiz quiz : db.getQuizzes()) {
            if (quiz.id == id) return quiz;
        }
        return null;
    }

    public List<Quiz> forCourse(int courseId) {
        List<Quiz> list = new ArrayList<>();
        for (Quiz quiz : db.getQuizzes()) {
            if (quiz.courseId == courseId) list.add(quiz);
        }
        return list;
    }

    /** Marks the answers (0-based option numbers, one per question) and records the attempt. */
    public QuizAttempt evaluate(Quiz quiz, User student, List<Integer> answers) {
        int score = 0;
        for (int i = 0; i < quiz.questions.size(); i++) {
            if (answers.get(i) == quiz.questions.get(i).correct) score++;
        }
        int total = quiz.questions.size();
        int percent = total == 0 ? 0 : score * 100 / total;
        QuizAttempt attempt = new QuizAttempt(db.nextId("attempt"), quiz.id, student.id, score, total, percent,
                percent >= quiz.passPercent);
        db.getAttempts().add(attempt);
        return attempt;
    }

    public List<QuizAttempt> attemptsOfStudent(int studentId, int quizId) {
        List<QuizAttempt> list = new ArrayList<>();
        for (QuizAttempt a : db.getAttempts()) {
            if (a.studentId == studentId && a.quizId == quizId) list.add(a);
        }
        return list;
    }

    public List<QuizAttempt> attemptsOfQuiz(int quizId) {
        List<QuizAttempt> list = new ArrayList<>();
        for (QuizAttempt a : db.getAttempts()) {
            if (a.quizId == quizId) list.add(a);
        }
        return list;
    }

    /** Best percentage the student reached on this quiz, or -1 if never attempted. */
    public int bestPercent(int studentId, int quizId) {
        int best = -1;
        for (QuizAttempt a : attemptsOfStudent(studentId, quizId)) best = Math.max(best, a.percent);
        return best;
    }
}

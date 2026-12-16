package com.lmspos.lms.repository.db;

import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.util.PasswordUtil;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** In-memory database. Data is cleared when the program closes. */
public class LMSDB {
    public static final String APP_NAME = "LMS_POS - Learning Management System";
    private static final LMSDB INSTANCE = new LMSDB();

    private final Map<String, Integer> counters = new HashMap<>();
    private final List<User> users = new ArrayList<>();
    private final List<Category> categories = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final List<Quiz> quizzes = new ArrayList<>();
    private final List<QuizAttempt> attempts = new ArrayList<>();
    private final List<Assignment> assignments = new ArrayList<>();
    private final List<Submission> submissions = new ArrayList<>();
    private final List<Certificate> certificates = new ArrayList<>();
    private final List<Announcement> announcements = new ArrayList<>();
    private final List<Notification> notifications = new ArrayList<>();

    private LMSDB() {
        seed();
    }

    public static LMSDB getInstance() { return INSTANCE; }

    public int nextId(String kind) {
        int id = counters.getOrDefault(kind, 0) + 1;
        counters.put(kind, id);
        return id;
    }

    public List<User> getUsers() { return users; }
    public List<Category> getCategories() { return categories; }
    public List<Course> getCourses() { return courses; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public List<Quiz> getQuizzes() { return quizzes; }
    public List<QuizAttempt> getAttempts() { return attempts; }
    public List<Assignment> getAssignments() { return assignments; }
    public List<Submission> getSubmissions() { return submissions; }
    public List<Certificate> getCertificates() { return certificates; }
    public List<Announcement> getAnnouncements() { return announcements; }
    public List<Notification> getNotifications() { return notifications; }

    // ---------- sample data so the system can be tried immediately ----------
    private User addUser(String name, String email, String password, String role) {
        String salt = PasswordUtil.newSalt();
        User user = new User(nextId("user"), name, email, salt, PasswordUtil.hash(password, salt), role);
        users.add(user);
        return user;
    }

    private Chapter addChapter(Course course, String title) {
        Chapter chapter = new Chapter(nextId("chapter"), title);
        course.chapters.add(chapter);
        return chapter;
    }

    private void addLesson(Chapter chapter, String title, String link, String notes) {
        chapter.lessons.add(new Lesson(nextId("lesson"), title, link, notes));
    }

    private void seed() {
        addUser("System Admin", "admin@lms.com", "Admin@123", User.ADMIN);
        User instructor = addUser("Rahul Verma", "instructor@lms.com", "Inst@123", User.INSTRUCTOR);
        addUser("Anita Singh", "student@lms.com", "Stud@123", User.STUDENT);

        for (String name : new String[]{"Programming", "Data Science", "Business", "Design"})
            categories.add(new Category(nextId("category"), name));

        Course java = new Course(nextId("course"), "Java Basics",
                "Learn Java from scratch: syntax, loops and object oriented basics.", 0, 1, instructor.id);
        java.status = Course.PUBLISHED;
        Chapter start = addChapter(java, "Getting Started");
        addLesson(start, "Introduction to Java", "https://docs.oracle.com/javase/tutorial/", "What Java is and where it is used.");
        addLesson(start, "Installing the JDK", "https://adoptium.net/", "Download and set up the JDK.");
        Chapter core = addChapter(java, "Core Concepts");
        addLesson(core, "Variables and Data Types", "https://www.w3schools.com/java/java_variables.asp", "int, double, String, boolean.");
        addLesson(core, "Loops and Conditions", "https://www.w3schools.com/java/java_for_loop.asp", "if, for, while.");
        courses.add(java);

        Quiz quiz = new Quiz(nextId("quiz"), java.id, "Java Basics Quiz", 60);
        quiz.questions.add(new Question("Which keyword is used to create an object?",
                Arrays.asList("new", "make", "create", "object"), 0));
        quiz.questions.add(new Question("Which data type stores whole numbers?",
                Arrays.asList("String", "int", "boolean", "double"), 1));
        quiz.questions.add(new Question("Which loop runs at least once?",
                Arrays.asList("for", "while", "do-while", "foreach"), 2));
        quizzes.add(quiz);

        assignments.add(new Assignment(nextId("assignment"), java.id, "Hello World Program",
                "Write a Java program that prints Hello World and paste your code.", 20, LocalDate.now().plusDays(30)));

        Course python = new Course(nextId("course"), "Intro to Python",
                "Beginner friendly Python programming.", 499, 1, instructor.id);
        python.status = Course.PENDING;
        Chapter pyStart = addChapter(python, "Python Basics");
        addLesson(pyStart, "What is Python?", "https://www.python.org/about/", "Overview of Python.");
        courses.add(python);
    }
}

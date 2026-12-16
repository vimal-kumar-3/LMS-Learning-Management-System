package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.*;
import com.lmspos.lms.util.InputHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CourseService {
    private final LMSDB db = LMSDB.getInstance();
    private final AuthService authService = new AuthService();

    // ---------- courses ----------
    public Course findCourse(int id) {
        for (Course course : db.getCourses()) {
            if (course.id == id) return course;
        }
        return null;
    }

    public List<Course> all() { return new ArrayList<>(db.getCourses()); }

    public List<Course> published() {
        List<Course> list = new ArrayList<>();
        for (Course course : db.getCourses()) {
            if (course.status.equals(Course.PUBLISHED)) list.add(course);
        }
        return list;
    }

    public List<Course> byStatus(String status) {
        List<Course> list = new ArrayList<>();
        for (Course course : db.getCourses()) {
            if (course.status.equals(status)) list.add(course);
        }
        return list;
    }

    public List<Course> byInstructor(int instructorId) {
        List<Course> list = new ArrayList<>();
        for (Course course : db.getCourses()) {
            if (course.instructorId == instructorId) list.add(course);
        }
        return list;
    }

    /** Search published courses. categoryId 0 means every category; empty keyword means every title. */
    public List<Course> search(String keyword, int categoryId) {
        List<Course> list = new ArrayList<>();
        String word = keyword.toLowerCase();
        for (Course course : published()) {
            boolean textMatch = word.isEmpty() || course.title.toLowerCase().contains(word)
                    || course.description.toLowerCase().contains(word);
            boolean categoryMatch = categoryId == 0 || course.categoryId == categoryId;
            if (textMatch && categoryMatch) list.add(course);
        }
        return list;
    }

    public Course createCourse(String title, String description, double price, int categoryId, int instructorId) {
        Course course = new Course(db.nextId("course"), title, description, price, categoryId, instructorId);
        db.getCourses().add(course);
        return course;
    }

    public String deleteCourse(Course course) {
        for (Enrollment e : db.getEnrollments()) {
            if (e.courseId == course.id) return "Cannot delete: students are enrolled. Unpublish the course instead.";
        }
        for (Iterator<Quiz> it = db.getQuizzes().iterator(); it.hasNext(); ) {
            Quiz quiz = it.next();
            if (quiz.courseId == course.id) {
                db.getAttempts().removeIf(a -> a.quizId == quiz.id);
                it.remove();
            }
        }
        for (Iterator<Assignment> it = db.getAssignments().iterator(); it.hasNext(); ) {
            Assignment assignment = it.next();
            if (assignment.courseId == course.id) {
                db.getSubmissions().removeIf(s -> s.assignmentId == assignment.id);
                it.remove();
            }
        }
        db.getAnnouncements().removeIf(a -> a.courseId == course.id);
        db.getCourses().remove(course);
        return "Course deleted.";
    }

    public String instructorName(Course course) { return authService.nameOf(course.instructorId); }

    // ---------- chapters and lessons ----------
    public List<Lesson> allLessons(Course course) {
        List<Lesson> list = new ArrayList<>();
        for (Chapter chapter : course.chapters) list.addAll(chapter.lessons);
        return list;
    }

    public Chapter addChapter(Course course, String title) {
        Chapter chapter = new Chapter(db.nextId("chapter"), title);
        course.chapters.add(chapter);
        return chapter;
    }

    public Chapter findChapter(Course course, int id) {
        for (Chapter chapter : course.chapters) {
            if (chapter.id == id) return chapter;
        }
        return null;
    }

    public Lesson findLesson(Course course, int id) {
        for (Lesson lesson : allLessons(course)) {
            if (lesson.id == id) return lesson;
        }
        return null;
    }

    public Chapter chapterOf(Course course, Lesson lesson) {
        for (Chapter chapter : course.chapters) {
            if (chapter.lessons.contains(lesson)) return chapter;
        }
        return null;
    }

    public Lesson addLesson(Chapter chapter, String title, String link, String notes) {
        Lesson lesson = new Lesson(db.nextId("lesson"), title, link, notes);
        chapter.lessons.add(lesson);
        return lesson;
    }

    public void deleteLesson(Course course, Lesson lesson) {
        Chapter chapter = chapterOf(course, lesson);
        if (chapter != null) chapter.lessons.remove(lesson);
        for (Enrollment e : db.getEnrollments()) e.completedLessons.remove(lesson.id);
    }

    /** Moves a lesson up (-1) or down (+1) inside its chapter. */
    public boolean moveLesson(Course course, Lesson lesson, int direction) {
        Chapter chapter = chapterOf(course, lesson);
        if (chapter == null) return false;
        int from = chapter.lessons.indexOf(lesson);
        int to = from + direction;
        if (to < 0 || to >= chapter.lessons.size()) return false;
        chapter.lessons.remove(from);
        chapter.lessons.add(to, lesson);
        return true;
    }

    // ---------- categories ----------
    public Category findCategory(int id) {
        for (Category category : db.getCategories()) {
            if (category.id == id) return category;
        }
        return null;
    }

    public String categoryName(int id) {
        Category category = findCategory(id);
        return category == null ? "-" : category.name;
    }

    public String addCategory(String name) {
        for (Category category : db.getCategories()) {
            if (category.name.equalsIgnoreCase(name)) return "This category already exists.";
        }
        db.getCategories().add(new Category(db.nextId("category"), name));
        return "Category added.";
    }

    public String deleteCategory(Category category) {
        for (Course course : db.getCourses()) {
            if (course.categoryId == category.id) return "Cannot delete: courses are using this category.";
        }
        db.getCategories().remove(category);
        return "Category deleted.";
    }

    public void printCategories() {
        System.out.println("\n--- Categories ---");
        if (db.getCategories().isEmpty()) System.out.println("No categories yet.");
        for (Category category : db.getCategories()) System.out.println(category.id + ". " + category.name);
    }

    /** Asks the user to choose a category. Returns 0 if there are none or the user cancels. */
    public int chooseCategory(boolean allowAll) {
        printCategories();
        if (db.getCategories().isEmpty()) return 0;
        while (true) {
            int id = InputHelper.readInt("Category number" + (allowAll ? " (0 = all)" : "") + ": ");
            if (allowAll && id == 0) return 0;
            if (findCategory(id) != null) return id;
            System.out.println("Category not found.");
        }
    }

    // ---------- printing ----------
    public String priceText(Course course) {
        return course.price == 0 ? "Free" : String.format("Rs.%.0f", course.price);
    }

    public void printCourseList(List<Course> list) {
        System.out.println("\n--- Courses ---");
        if (list.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.printf("%-4s %-26s %-14s %-16s %-8s %-10s %s%n", "ID", "Title", "Category", "Instructor", "Price", "Status", "Lessons");
        for (Course c : list) {
            System.out.printf("%-4d %-26s %-14s %-16s %-8s %-10s %d%n", c.id, cut(c.title, 26), cut(categoryName(c.categoryId), 14),
                    cut(instructorName(c), 16), priceText(c), c.status, allLessons(c).size());
        }
    }

    public void printCourseDetails(Course c) {
        System.out.println("\n===== " + c.title + " =====");
        System.out.println("Description : " + c.description);
        System.out.println("Category    : " + categoryName(c.categoryId));
        System.out.println("Instructor  : " + instructorName(c));
        System.out.println("Price       : " + priceText(c));
        System.out.println("Status      : " + c.status);
        printStructure(c);
    }

    public void printStructure(Course c) {
        System.out.println("\n--- Chapters and Lessons ---");
        if (c.chapters.isEmpty()) System.out.println("No chapters yet.");
        int number = 1;
        for (Chapter chapter : c.chapters) {
            System.out.println("Chapter " + number++ + " [id " + chapter.id + "]: " + chapter.title);
            if (chapter.lessons.isEmpty()) System.out.println("    (no lessons)");
            for (Lesson lesson : chapter.lessons) System.out.println("    Lesson [id " + lesson.id + "] " + lesson.title);
        }
    }

    /** Shows the list and lets the user choose one. Returns null if cancelled or not found. */
    public Course pick(List<Course> list, String prompt) {
        if (list.isEmpty()) {
            System.out.println("No courses available.");
            return null;
        }
        printCourseList(list);
        int id = InputHelper.readInt(prompt + " (0 = cancel): ");
        if (id == 0) return null;
        for (Course course : list) {
            if (course.id == id) return course;
        }
        System.out.println("Course not found in this list.");
        return null;
    }

    private String cut(String text, int max) {
        return text.length() <= max ? text : text.substring(0, max - 1) + ".";
    }
}

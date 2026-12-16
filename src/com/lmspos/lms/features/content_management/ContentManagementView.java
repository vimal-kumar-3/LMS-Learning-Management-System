package com.lmspos.lms.features.content_management;

import com.lmspos.lms.repository.dto.Chapter;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Lesson;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class ContentManagementView {
    private final ContentManagementModel model = new ContentManagementModel();

    public void display() {
        Course course = model.pick(model.myCourses(Session.get()), "Course ID to manage");
        if (course == null) return;
        while (true) {
            System.out.println("\n===== CONTENT: " + course.title + " =====\n1. View Chapters & Lessons\n2. Add Chapter\n3. Rename Chapter\n4. Delete Chapter\n5. Add Lesson\n6. Update Lesson\n7. Delete Lesson\n8. Change Lesson Order\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: model.showStructure(course); break;
                case 2: model.addChapter(course, InputHelper.readText("Chapter title: ")); System.out.println("Chapter added."); break;
                case 3: renameChapter(course); break;
                case 4: deleteChapter(course); break;
                case 5: addLesson(course); break;
                case 6: updateLesson(course); break;
                case 7: deleteLesson(course); break;
                case 8: moveLesson(course); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Chapter pickChapter(Course course) {
        model.showStructure(course);
        if (course.chapters.isEmpty()) return null;
        Chapter chapter = model.findChapter(course, InputHelper.readInt("Chapter id: "));
        if (chapter == null) System.out.println("Chapter not found.");
        return chapter;
    }

    private Lesson pickLesson(Course course) {
        model.showStructure(course);
        Lesson lesson = model.findLesson(course, InputHelper.readInt("Lesson id: "));
        if (lesson == null) System.out.println("Lesson not found.");
        return lesson;
    }

    private void renameChapter(Course course) {
        Chapter chapter = pickChapter(course);
        if (chapter != null) System.out.println(model.renameChapter(chapter, InputHelper.readText("New title: ")));
    }

    private void deleteChapter(Course course) {
        Chapter chapter = pickChapter(course);
        if (chapter != null) System.out.println(model.deleteChapter(course, chapter));
    }

    private void addLesson(Course course) {
        Chapter chapter = pickChapter(course);
        if (chapter == null) {
            if (course.chapters.isEmpty()) System.out.println("Add a chapter first.");
            return;
        }
        String title = InputHelper.readText("Lesson title: ");
        String link = InputHelper.readText("Learning material link (URL): ");
        String notes = InputHelper.readOptional("Short notes (optional): ");
        System.out.println(model.addLesson(course, chapter, title, link, notes));
    }

    private void updateLesson(Course course) {
        Lesson lesson = pickLesson(course);
        if (lesson == null) return;
        System.out.println("Press Enter to keep the current value.");
        String title = InputHelper.readOptional("Title [" + lesson.title + "]: ");
        String link = InputHelper.readOptional("Link [" + lesson.link + "]: ");
        String notes = InputHelper.readOptional("Notes [" + lesson.notes + "]: ");
        if (!title.isEmpty()) lesson.title = title;
        if (!link.isEmpty()) lesson.link = link;
        if (!notes.isEmpty()) lesson.notes = notes;
        System.out.println("Lesson updated.");
    }

    private void deleteLesson(Course course) {
        Lesson lesson = pickLesson(course);
        if (lesson != null && InputHelper.readYesNo("Delete '" + lesson.title + "'?"))
            System.out.println(model.deleteLesson(course, lesson));
    }

    private void moveLesson(Course course) {
        Lesson lesson = pickLesson(course);
        if (lesson == null) return;
        System.out.println("1. Move up\n2. Move down");
        int choice = InputHelper.readInt("Enter your choice: ", 1, 2);
        System.out.println(model.move(course, lesson, choice == 1 ? -1 : 1));
    }
}

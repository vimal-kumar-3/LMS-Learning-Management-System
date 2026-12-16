package com.lmspos.lms.features.content_management;

import com.lmspos.lms.repository.dto.Chapter;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Lesson;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.NotificationService;
import java.util.List;

public class ContentManagementModel {
    private final CourseService courseService = new CourseService();
    private final NotificationService notifications = new NotificationService();

    public List<Course> myCourses(User me) { return courseService.byInstructor(me.id); }
    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }
    public void showStructure(Course course) { courseService.printStructure(course); }
    public Chapter findChapter(Course course, int id) { return courseService.findChapter(course, id); }
    public Lesson findLesson(Course course, int id) { return courseService.findLesson(course, id); }

    public void addChapter(Course course, String title) { courseService.addChapter(course, title); }

    public String renameChapter(Chapter chapter, String title) {
        chapter.title = title;
        return "Chapter renamed.";
    }

    public String deleteChapter(Course course, Chapter chapter) {
        if (!chapter.lessons.isEmpty()) return "Delete or move the lessons first. Only empty chapters can be deleted.";
        course.chapters.remove(chapter);
        return "Chapter deleted.";
    }

    public String addLesson(Course course, Chapter chapter, String title, String link, String notes) {
        Lesson lesson = courseService.addLesson(chapter, title, link, notes);
        if (course.status.equals(Course.PUBLISHED))
            notifications.notifyCourseStudents(course, "Course updated: new lesson '" + lesson.title + "' added to " + course.title);
        return "Lesson added.";
    }

    public String deleteLesson(Course course, Lesson lesson) {
        courseService.deleteLesson(course, lesson);
        return "Lesson deleted.";
    }

    public String move(Course course, Lesson lesson, int direction) {
        return courseService.moveLesson(course, lesson, direction) ? "Lesson moved." : "The lesson cannot move any further.";
    }
}

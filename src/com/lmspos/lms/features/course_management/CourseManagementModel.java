package com.lmspos.lms.features.course_management;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.NotificationService;
import java.util.ArrayList;
import java.util.List;

public class CourseManagementModel {
    private final CourseService courseService = new CourseService();
    private final NotificationService notifications = new NotificationService();

    public List<Course> myCourses(User me) { return courseService.byInstructor(me.id); }
    public void showList(User me) { courseService.printCourseList(myCourses(me)); }
    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }
    public int chooseCategory() { return courseService.chooseCategory(false); }
    public void showDetails(Course course) { courseService.printCourseDetails(course); }
    public String delete(Course course) { return courseService.deleteCourse(course); }

    public Course create(User me, String title, String description, double price, int categoryId) {
        return courseService.createCourse(title, description, price, categoryId, me.id);
    }

    public List<Course> submittable(User me) {
        List<Course> list = new ArrayList<>();
        for (Course c : myCourses(me)) {
            if (c.status.equals(Course.DRAFT) || c.status.equals(Course.REJECTED)) list.add(c);
        }
        return list;
    }

    public String submitForApproval(Course course) {
        if (courseService.allLessons(course).isEmpty()) return "Add at least one lesson before submitting.";
        course.status = Course.PENDING;
        notifications.notifyAdmins("Course waiting for approval: " + course.title);
        return "Course submitted. An admin will review it.";
    }

    public void notifyUpdated(Course course) {
        if (course.status.equals(Course.PUBLISHED))
            notifications.notifyCourseStudents(course, "Course updated: " + course.title + " has new details.");
    }
}

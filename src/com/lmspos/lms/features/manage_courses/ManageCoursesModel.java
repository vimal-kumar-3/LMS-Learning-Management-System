package com.lmspos.lms.features.manage_courses;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.AuthService;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.NotificationService;
import java.util.ArrayList;
import java.util.List;

public class ManageCoursesModel {
    private final CourseService courseService = new CourseService();
    private final AuthService authService = new AuthService();
    private final NotificationService notifications = new NotificationService();

    public List<Course> all() { return courseService.all(); }
    public List<Course> pending() { return courseService.byStatus(Course.PENDING); }
    public List<Course> published() { return courseService.byStatus(Course.PUBLISHED); }
    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }
    public void showDetails(Course course) { courseService.printCourseDetails(course); }
    public String delete(Course course) { return courseService.deleteCourse(course); }

    public String approve(Course course) {
        course.status = Course.PUBLISHED;
        notifications.notify(course.instructorId, "Your course '" + course.title + "' was approved and published.");
        return "Course approved and published.";
    }

    public String reject(Course course, String reason) {
        course.status = Course.REJECTED;
        notifications.notify(course.instructorId, "Your course '" + course.title + "' was rejected. Reason: " + reason);
        return "Course rejected.";
    }

    public String unpublish(Course course) {
        course.status = Course.DRAFT;
        notifications.notify(course.instructorId, "Your course '" + course.title + "' was unpublished by the admin.");
        notifications.notifyCourseStudents(course, "The course '" + course.title + "' is temporarily unpublished.");
        return "Course unpublished.";
    }

    public List<User> activeInstructors() {
        List<User> list = new ArrayList<>();
        for (User u : authService.byRole(User.INSTRUCTOR)) {
            if (u.approved && u.active) list.add(u);
        }
        return list;
    }

    public User findInstructor(int id) {
        for (User u : activeInstructors()) {
            if (u.id == id) return u;
        }
        return null;
    }

    public String reassign(Course course, User instructor) {
        course.instructorId = instructor.id;
        notifications.notify(instructor.id, "You were assigned to the course: " + course.title);
        return "Course assigned to " + instructor.name + ".";
    }
}

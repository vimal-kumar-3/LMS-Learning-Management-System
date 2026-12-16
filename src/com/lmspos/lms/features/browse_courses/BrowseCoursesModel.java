package com.lmspos.lms.features.browse_courses;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.EnrollmentService;
import java.util.List;

public class BrowseCoursesModel {
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();

    public List<Course> all() { return courseService.published(); }
    public List<Course> search(String keyword, int categoryId) { return courseService.search(keyword, categoryId); }
    public int chooseCategory() { return courseService.chooseCategory(true); }
    public Course pick(List<Course> list, String prompt) { return courseService.pick(list, prompt); }
    public void showDetails(Course course) { courseService.printCourseDetails(course); }
    public void showList(List<Course> list) { courseService.printCourseList(list); }
    public String enroll(User student, Course course) { return enrollmentService.enroll(student, course); }
}

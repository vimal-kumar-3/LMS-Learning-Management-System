package com.lmspos.lms.features.browse_courses;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;
import java.util.List;

public class BrowseCoursesView {
    private final BrowseCoursesModel model = new BrowseCoursesModel();

    public void display() {
        while (true) {
            System.out.println("\n===== BROWSE COURSES =====\n1. All Courses\n2. Search by Keyword\n3. Filter by Category\n4. View Course Details\n5. Enroll in a Course\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: model.showList(model.all()); break;
                case 2: model.showList(model.search(InputHelper.readText("Search: "), 0)); break;
                case 3: model.showList(model.search("", model.chooseCategory())); break;
                case 4: details(); break;
                case 5: enroll(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Course pick() {
        List<Course> list = model.all();
        return model.pick(list, "Course ID");
    }

    private void details() {
        Course course = pick();
        if (course != null) model.showDetails(course);
    }

    private void enroll() {
        Course course = pick();
        if (course != null) System.out.println(model.enroll(Session.get(), course));
    }
}

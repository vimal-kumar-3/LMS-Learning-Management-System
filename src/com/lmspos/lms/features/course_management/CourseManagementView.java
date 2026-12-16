package com.lmspos.lms.features.course_management;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class CourseManagementView {
    private final CourseManagementModel model = new CourseManagementModel();

    public void display() {
        while (true) {
            System.out.println("\n===== MY COURSES =====\n1. Create Course\n2. List My Courses\n3. View Course Details\n4. Update Course\n5. Delete Course\n6. Submit Course for Approval\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: create(); break;
                case 2: model.showList(Session.get()); break;
                case 3: details(); break;
                case 4: update(); break;
                case 5: delete(); break;
                case 6: submit(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Course pick() { return model.pick(model.myCourses(Session.get()), "Course ID"); }

    private void create() {
        int categoryId = model.chooseCategory();
        if (categoryId == 0) {
            System.out.println("No categories exist. Ask the admin to add a category first.");
            return;
        }
        String title = InputHelper.readText("Course title: ");
        String description = InputHelper.readText("Description: ");
        double price = InputHelper.readDouble("Price in Rs. (0 = free): ", 0, 1000000);
        Course course = model.create(Session.get(), title, description, price, categoryId);
        System.out.println("Course created (id " + course.id + ", status DRAFT). Add chapters and lessons, then submit it for approval.");
    }

    private void details() {
        Course course = pick();
        if (course != null) model.showDetails(course);
    }

    private void update() {
        Course course = pick();
        if (course == null) return;
        System.out.println("Press Enter to keep the current value.");
        String title = InputHelper.readOptional("Title [" + course.title + "]: ");
        String description = InputHelper.readOptional("Description [" + course.description + "]: ");
        String price = InputHelper.readOptional("Price [" + course.price + "]: ");
        if (!title.isEmpty()) course.title = title;
        if (!description.isEmpty()) course.description = description;
        if (!price.isEmpty()) {
            try {
                double value = Double.parseDouble(price);
                if (value < 0) System.out.println("Price cannot be negative. Price not changed.");
                else course.price = value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid price. Price not changed.");
            }
        }
        if (InputHelper.readYesNo("Change category?")) {
            int categoryId = model.chooseCategory();
            if (categoryId != 0) course.categoryId = categoryId;
        }
        model.notifyUpdated(course);
        System.out.println("Course updated.");
    }

    private void delete() {
        Course course = pick();
        if (course == null) return;
        if (InputHelper.readYesNo("Delete '" + course.title + "'?")) System.out.println(model.delete(course));
    }

    private void submit() {
        Course course = model.pick(model.submittable(Session.get()), "Course ID to submit");
        if (course != null) System.out.println(model.submitForApproval(course));
    }
}

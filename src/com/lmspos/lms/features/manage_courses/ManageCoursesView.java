package com.lmspos.lms.features.manage_courses;

import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.util.InputHelper;
import java.util.List;

public class ManageCoursesView {
    private final ManageCoursesModel model = new ManageCoursesModel();

    public void display() {
        while (true) {
            System.out.println("\n===== MANAGE COURSES =====\n1. List All Courses\n2. View Course Details\n3. Approve / Reject Pending Courses\n4. Unpublish Course\n5. Assign Instructor to Course\n6. Delete Course\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: showAll(); break;
                case 2: details(); break;
                case 3: review(); break;
                case 4: unpublish(); break;
                case 5: reassign(); break;
                case 6: delete(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void showAll() {
        Course course = model.pick(model.all(), "Course ID to open");
        if (course != null) model.showDetails(course);
    }

    private void details() { showAll(); }

    private void review() {
        List<Course> pending = model.pending();
        if (pending.isEmpty()) {
            System.out.println("No courses are waiting for approval.");
            return;
        }
        Course course = model.pick(pending, "Course ID to review");
        if (course == null) return;
        model.showDetails(course);
        System.out.println("1. Approve and publish\n2. Reject\n0. Cancel");
        int choice = InputHelper.readInt("Enter your choice: ", 0, 2);
        if (choice == 1) System.out.println(model.approve(course));
        else if (choice == 2) System.out.println(model.reject(course, InputHelper.readText("Reason: ")));
    }

    private void unpublish() {
        Course course = model.pick(model.published(), "Course ID to unpublish");
        if (course != null) System.out.println(model.unpublish(course));
    }

    private void reassign() {
        Course course = model.pick(model.all(), "Course ID");
        if (course == null) return;
        List<User> instructors = model.activeInstructors();
        if (instructors.isEmpty()) {
            System.out.println("No active instructors available.");
            return;
        }
        System.out.println("\n--- Instructors ---");
        for (User u : instructors) System.out.println(u.id + ". " + u.name);
        User instructor = model.findInstructor(InputHelper.readInt("Instructor ID: "));
        if (instructor == null) System.out.println("Instructor not found.");
        else System.out.println(model.reassign(course, instructor));
    }

    private void delete() {
        Course course = model.pick(model.all(), "Course ID to delete");
        if (course == null) return;
        if (InputHelper.readYesNo("Delete '" + course.title + "'?")) System.out.println(model.delete(course));
    }
}

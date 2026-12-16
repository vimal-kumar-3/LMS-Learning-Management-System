package com.lmspos.lms.features.admin;

import com.lmspos.lms.features.manage_users.ManageUsersView;
import com.lmspos.lms.features.manage_courses.ManageCoursesView;
import com.lmspos.lms.features.notification.NotificationView;
import com.lmspos.lms.features.profile.ProfileView;
import com.lmspos.lms.repository.dto.Category;
import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.services.NotificationService;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class AdminMenuView {
    private final AdminMenuModel model = new AdminMenuModel();
    private final NotificationService notifications = new NotificationService();

    public void display() {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====\n" + notifications.greeting(Session.get()));
            System.out.println("1. Manage Students\n2. Manage Instructors\n3. Manage Courses\n4. Manage Categories\n5. Reports\n6. My Profile\n7. Notifications\n0. Logout");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: new ManageUsersView(User.STUDENT).display(); break;
                case 2: new ManageUsersView(User.INSTRUCTOR).display(); break;
                case 3: new ManageCoursesView().display(); break;
                case 4: categories(); break;
                case 5: System.out.println(model.report()); break;
                case 6: new ProfileView().display(); break;
                case 7: new NotificationView().display(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void categories() {
        while (true) {
            model.showCategories();
            System.out.println("\n1. Add Category\n2. Rename Category\n3. Delete Category\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: System.out.println(model.addCategory(InputHelper.readText("Category name: "))); break;
                case 2: rename(); break;
                case 3: delete(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private Category pick() {
        Category category = model.findCategory(InputHelper.readInt("Category number: "));
        if (category == null) System.out.println("Category not found.");
        return category;
    }

    private void rename() {
        Category category = pick();
        if (category != null) System.out.println(model.renameCategory(category, InputHelper.readText("New name: ")));
    }

    private void delete() {
        Category category = pick();
        if (category != null) System.out.println(model.deleteCategory(category));
    }
}

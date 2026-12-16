package com.lmspos.lms.features.main_menu;

import com.lmspos.lms.features.admin.AdminMenuView;
import com.lmspos.lms.features.instructor.InstructorMenuView;
import com.lmspos.lms.features.student.StudentMenuView;
import com.lmspos.lms.repository.dto.User;

public class MainMenuView {
    private final MainMenuModel model = new MainMenuModel();

    /** Opens the menu that belongs to the logged-in user's role. */
    public void display() {
        String role = model.roleOfCurrentUser();
        if (role.equals(User.ADMIN)) new AdminMenuView().display();
        else if (role.equals(User.INSTRUCTOR)) new InstructorMenuView().display();
        else new StudentMenuView().display();
        model.logout();
        System.out.println("Logged out.");
    }
}

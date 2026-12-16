package com.lmspos.lms.features.profile;

import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.util.InputHelper;
import com.lmspos.lms.util.Session;

public class ProfileView {
    private final ProfileModel model = new ProfileModel();

    public void display() {
        User user = Session.get();
        while (true) {
            System.out.println(model.show(user));
            System.out.println("\n1. Change Name\n2. Change Bio\n3. Change Password\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: user.name = InputHelper.readText("New name: "); System.out.println("Name updated."); break;
                case 2: user.bio = InputHelper.readText("New bio: "); System.out.println("Bio updated."); break;
                case 3: changePassword(user); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void changePassword(User user) {
        String oldPassword = InputHelper.readText("Old password: ");
        String newPassword = InputHelper.readText("New password (min 6 characters): ");
        System.out.println(model.changePassword(user, oldPassword, newPassword));
    }
}

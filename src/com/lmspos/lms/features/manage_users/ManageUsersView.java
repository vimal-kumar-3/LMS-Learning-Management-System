package com.lmspos.lms.features.manage_users;

import com.lmspos.lms.repository.dto.User;
import com.lmspos.lms.util.InputHelper;

public class ManageUsersView {
    private final ManageUsersModel model;
    private final String role;

    public ManageUsersView(String role) {
        this.role = role;
        this.model = new ManageUsersModel(role);
    }

    public void display() {
        boolean instructors = role.equals(User.INSTRUCTOR);
        while (true) {
            System.out.println("\n===== MANAGE " + role + "S =====\n1. List\n2. View Details\n3. Activate / Deactivate"
                    + (instructors ? "\n4. Approve / Reject Instructor" : "") + "\n0. Back");
            switch (InputHelper.readInt("Enter your choice: ")) {
                case 1: model.printList(); break;
                case 2: showDetails(); break;
                case 3: toggle(); break;
                case 4:
                    if (instructors) approveOrReject(); else System.out.println("Invalid choice!");
                    break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private User pick() {
        model.printList();
        if (model.list().isEmpty()) return null;
        User user = model.find(InputHelper.readInt("User ID (0 = cancel): "));
        if (user == null) System.out.println("User not found.");
        return user;
    }

    private void showDetails() {
        User user = pick();
        if (user != null) System.out.println(model.details(user));
    }

    private void toggle() {
        User user = pick();
        if (user != null) System.out.println(model.toggleActive(user));
    }

    private void approveOrReject() {
        User user = pick();
        if (user == null) return;
        if (user.approved) {
            System.out.println("This instructor is already approved.");
            return;
        }
        System.out.println("1. Approve\n2. Reject");
        int choice = InputHelper.readInt("Enter your choice: ", 1, 2);
        System.out.println(choice == 1 ? model.approve(user) : model.reject(user));
    }
}

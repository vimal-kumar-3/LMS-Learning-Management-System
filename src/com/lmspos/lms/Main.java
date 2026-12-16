package com.lmspos.lms;

import com.lmspos.lms.features.registration.RegistrationView;
import com.lmspos.lms.features.signin.SigninView;
import com.lmspos.lms.features.main_menu.MainMenuView;
import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.services.CertificateService;
import com.lmspos.lms.repository.dto.Certificate;
import com.lmspos.lms.util.InputHelper;

public class Main {
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== " + LMSDB.APP_NAME + " =====\n1. Register\n2. Login\n3. Verify Certificate\n4. Exit");
            int choice = InputHelper.readInt("Enter your choice: ");
            if (choice == 1) new RegistrationView().getRegistrationDetails();
            else if (choice == 2) {
                if (new SigninView().getSigninDetails()) new MainMenuView().display();
            }
            else if (choice == 3) verifyCertificate();
            else if (choice == 4) break;
            else System.out.println("Invalid choice!");
        }
        System.out.println("Thank you for using " + LMSDB.APP_NAME + "!");
    }

    private static void verifyCertificate() {
        CertificateService service = new CertificateService();
        Certificate cert = service.verify(InputHelper.readText("Certificate ID: "));
        if (cert == null) System.out.println("Invalid certificate. No record found.");
        else {
            System.out.println("Valid certificate!");
            service.print(cert);
        }
    }
}

//Email: admin@lms.com
//Password: Admin@123

//  Ye nahi kaya esme
//===== INSTRUCTOR DASHBOARD =====
//
//        1. Create Course
//2. Manage My Courses
//3. Upload Course Materials
//4. Manage Lessons
//5. View Enrolled Students
//6. View Assignments
//7. Create Quizzes
//8. View Student Results
//9. Logout
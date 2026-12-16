# LMS_POS – Learning Management System

LMS_POS is a Java-based console application designed to manage online learning activities through three role-based dashboards: Admin, Instructor, and Student.

The system provides user authentication, instructor approval, course management, learning content management, quizzes, assignments, student progress tracking, notifications, reports, and certificate generation.

The project follows a modular architecture inspired by the Model-View-Service pattern.

---

## Features

### 1. Authentication and User Management

- Student and Instructor registration.
- User login and logout.
- Role-based access control.
- Password hashing with individual salts.
- Email validation.
- Duplicate email checking.
- Password validation.
- Profile management.
- Password change functionality.
- Instructor account approval and rejection by Admin.
- Account activation and deactivation.

### 2. Admin Management

- Manage student accounts.
- Manage instructor accounts.
- View user details.
- Activate and deactivate user accounts.
- Approve or reject instructor registrations.
- Manage all courses.
- Approve or reject submitted courses.
- Publish and unpublish courses.
- Assign instructors to courses.
- Delete courses.
- Add, rename, and delete course categories.
- View system reports.
- Manage notifications.

### 3. Instructor Management

- Create new courses.
- View and manage personal courses.
- Update course information.
- Delete courses.
- Submit courses for admin approval.
- Create and manage chapters.
- Add, update, and delete lessons.
- Reorder lessons.
- Add learning material URLs and notes.
- Create MCQ quizzes.
- Add questions and answer options.
- Configure quiz passing marks.
- Create assignments with deadlines.
- View student submissions.
- Evaluate assignments and provide feedback.
- View enrolled students.
- Post course announcements.
- Monitor student learning progress.
- View course reports.
- Manage profile and notifications.

### 4. Student Management

- Browse available courses.
- Search courses by keyword.
- Filter courses by category.
- View course details.
- Enroll in published courses.
- View enrolled courses.
- Access course chapters and lessons.
- Open learning material links.
- Mark lessons as completed.
- Track course progress.
- Attempt MCQ quizzes.
- View quiz scores and attempts.
- Submit and update assignments.
- View assignment grades and instructor feedback.
- View overall performance.
- View course announcements.
- Manage profile and notifications.
- Claim course completion certificates.
- View issued certificates.

### 5. Quiz Management

- Create quizzes for courses.
- Add multiple-choice questions.
- Add answer options.
- Specify correct answers.
- Configure passing percentage.
- Automatically evaluate quiz attempts.
- Track quiz scores and results.
- Allow students to attempt quizzes again.

### 6. Assignment Management

- Create assignments.
- Add assignment descriptions.
- Set assignment deadlines.
- Configure maximum marks.
- View student submissions.
- Submit and update assignments.
- Evaluate student submissions.
- Provide marks and feedback.
- Notify students about assignment-related updates.

### 7. Learning Progress Tracking

- Track total course lessons.
- Track completed lessons.
- Calculate lesson completion percentage.
- Monitor quiz performance.
- Track assignment performance.
- View overall course progress.
- Check course completion requirements.

### 8. Certificate Management

- Generate unique certificate IDs.
- Issue certificates after course completion.
- View student certificates.
- Verify certificates using their unique IDs.
- Display student name, course name, and issue date.

### 9. Notification Management

- Instructor registration notifications.
- Instructor approval-related notifications.
- Course approval and rejection notifications.
- Student enrollment notifications.
- Assignment notifications.
- Assignment submission notifications.
- Assignment grading notifications.
- Certificate issuance notifications.
- Course announcements.

---

## User Roles

The application provides three different role-based dashboards.

### Admin Dashboard

The Admin manages the overall learning management system.

Main Menu:

1. Manage Students
2. Manage Instructors
3. Manage Courses
4. Manage Categories
5. Reports
6. My Profile
7. Notifications
0. Logout

### Instructor Dashboard

Instructors manage their courses, learning materials, assessments, and enrolled students.

Main Menu:

1. My Courses
2. Course Content (Chapters & Lessons)
3. Quizzes & Assignments
4. Announcements
5. My Students
6. Reports
7. My Profile
8. Notifications
0. Logout

### Student Dashboard

Students access courses, learning content, assessments, and certificates.

Main Menu:

1. Browse & Enroll in Courses
2. My Courses (Learn)
3. Quizzes & Assignments
4. My Performance
5. Certificates
6. Announcements
7. My Profile
8. Notifications
0. Logout

---

## Application Workflow

### Registration and Login

1. The user opens the application.
2. Selects Register.
3. Chooses Student or Instructor.
4. Enters name, email, and password.
5. The system validates the registration details.
6. The user logs in with registered credentials.
7. The system identifies the user's role and opens the corresponding dashboard.

### Instructor Approval Workflow

1. An instructor registers an account.
2. The account is created with pending approval status.
3. The instructor cannot log in until approval.
4. Admin opens Manage Instructors.
5. Admin reviews the instructor registration.
6. Admin approves or rejects the request.
7. After approval, the instructor can log in and access the Instructor Dashboard.

### Course Management Workflow

1. Instructor creates a course.
2. Adds course information and selects a category.
3. Creates chapters and lessons.
4. Submits the course for approval.
5. Admin reviews the submitted course.
6. Admin approves or rejects the course.
7. Approved and published courses become available to students.
8. Students can browse and enroll in available courses.

### Student Learning Workflow

1. Student logs in.
2. Browses available courses.
3. Enrolls in a course.
4. Accesses course lessons.
5. Completes lessons.
6. Attempts quizzes.
7. Submits assignments.
8. Instructor evaluates assignments.
9. Student tracks learning progress and performance.
10. Student claims a certificate after satisfying course completion requirements.

---

## Certificate Verification

The system generates a unique certificate ID after successful course completion.

Students can view their issued certificates from the Student Dashboard.

Certificates can also be verified through the application's main menu using their unique certificate ID.

---

## Project Architecture

The project follows a modular architecture inspired by the Model-View-Service pattern.

- **Features:** Contains separate Model and View classes for application modules.
- **Repository:** Contains data transfer objects and the LMS data management class.
- **Services:** Handles application business logic.
- **Util:** Contains shared utility classes for input handling, password hashing, and session management.

### Project Folder Structure

```text
LMS_POS/
│
├── src/
│   └── com/
│       └── lmspos/
│           └── lms/
│               │
│               ├── Main.java
│               │
│               ├── features/
│               │   ├── admin/
│               │   ├── assessment/
│               │   ├── browse_courses/
│               │   ├── content_management/
│               │   ├── course_management/
│               │   ├── instructor/
│               │   ├── learning/
│               │   ├── main_menu/
│               │   ├── manage_courses/
│               │   ├── manage_users/
│               │   ├── notification/
│               │   ├── profile/
│               │   ├── registration/
│               │   ├── signin/
│               │   ├── student/
│               │   └── student_assessment/
│               │
│               ├── repository/
│               │   ├── db/
│               │   │   └── LMSDB.java
│               │   │
│               │   └── dto/
│               │       ├── Announcement.java
│               │       ├── Assignment.java
│               │       ├── Category.java
│               │       ├── Certificate.java
│               │       ├── Chapter.java
│               │       ├── Course.java
│               │       ├── Enrollment.java
│               │       ├── Lesson.java
│               │       ├── Notification.java
│               │       ├── Question.java
│               │       ├── Quiz.java
│               │       ├── QuizAttempt.java
│               │       ├── Submission.java
│               │       └── User.java
│               │
│               ├── services/
│               │   ├── AssignmentService.java
│               │   ├── AuthService.java
│               │   ├── CertificateService.java
│               │   ├── CourseService.java
│               │   ├── EnrollmentService.java
│               │   ├── NotificationService.java
│               │   ├── ProgressService.java
│               │   ├── QuizService.java
│               │   └── ReportService.java
│               │
│               └── util/
│                   ├── InputHelper.java
│                   ├── PasswordUtil.java
│                   └── Session.java
│
├── README.md
└── .gitignore
```

---

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java OOP | Object-oriented programming |
| Java Collections Framework | Managing application data |
| ArrayList | Collection management |
| HashMap | Data lookup and ID management |
| Java Time API | Dates, deadlines, and timestamps |
| SHA-256 | Password hashing |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Source code hosting |

---

## Prerequisites

- Java Development Kit (JDK 8 or later).
- IntelliJ IDEA or another Java IDE.

Verify Java installation:

```bash
java -version
javac -version
```

---

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/vimal-kumar-3/LMS-Learning-Management-System
```

### 2. Open the Project

1. Open IntelliJ IDEA.
2. Select Open Project.
3. Choose the downloaded LMS_POS folder.
4. Configure the installed JDK.

### 3. Compile the Application

For Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force out

javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
```

For Linux, macOS, or Git Bash:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

---

## Running the Application

After successful compilation, execute:

```bash
java -cp out com.lmspos.lms.Main
```

Alternatively, open `Main.java` in IntelliJ IDEA and click Run.

The application starts with the following menu:

```text
===== LMS_POS - Learning Management System =====

1. Register
2. Login
3. Verify Certificate
4. Exit

Enter your choice:
```

---

## Demo Credentials

The application includes predefined demo accounts for testing.

| Role | Email | Password |
|---|---|---|
| Admin | admin@lms.com | Admin@123 |
| Instructor | instructor@lms.com | Inst@123 |
| Student | student@lms.com | Stud@123 |

New instructors must receive Admin approval before logging in.

---

## Sample Data

The application initializes sample data, including:

- Admin account.
- Approved Instructor account.
- Student account.
- Programming, Data Science, Business, and Design categories.
- Java Basics course.
- Intro to Python course.
- Sample chapters and lessons.
- Java quiz with sample questions.
- Sample assignment.

---

## Project Information

**Project Name:** LMS_POS – Learning Management System

**Project Type:** Java Console Application

**Architecture:** Modular Model-View-Service-inspired Architecture

**Programming Language:** Java

**IDE:** IntelliJ IDEA

**Version Control:** Git and GitHub

---

*Developed as an educational project to demonstrate Java programming, object-oriented design, modular architecture, and the implementation of a role-based Learning Management System.*

package com.lmspos.lms.services;

import com.lmspos.lms.repository.db.LMSDB;
import com.lmspos.lms.repository.dto.Certificate;
import com.lmspos.lms.repository.dto.Course;
import com.lmspos.lms.repository.dto.Enrollment;
import com.lmspos.lms.repository.dto.User;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CertificateService {
    private static final String CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private final LMSDB db = LMSDB.getInstance();
    private final SecureRandom random = new SecureRandom();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final ProgressService progressService = new ProgressService();
    private final CourseService courseService = new CourseService();
    private final AuthService authService = new AuthService();

    public Certificate findFor(int studentId, int courseId) {
        for (Certificate c : db.getCertificates()) {
            if (c.studentId == studentId && c.courseId == courseId) return c;
        }
        return null;
    }

    public Certificate verify(String id) {
        for (Certificate c : db.getCertificates()) {
            if (c.id.equalsIgnoreCase(id.trim())) return c;
        }
        return null;
    }

    public List<Certificate> forStudent(int studentId) {
        List<Certificate> list = new ArrayList<>();
        for (Certificate c : db.getCertificates()) {
            if (c.studentId == studentId) list.add(c);
        }
        return list;
    }

    /** Issues the certificate if the course is complete. Returns a message for the user. */
    public String issue(User student, Course course) {
        Enrollment enrollment = enrollmentService.find(student.id, course.id);
        if (enrollment == null) return "You are not enrolled in this course.";
        if (findFor(student.id, course.id) != null) return "Certificate already issued. ID: " + findFor(student.id, course.id).id;
        List<String> pending = progressService.pending(enrollment);
        if (!pending.isEmpty()) {
            StringBuilder text = new StringBuilder("Course is not complete yet. Still pending:");
            for (String item : pending) text.append("\n  - ").append(item);
            return text.toString();
        }
        Certificate cert = new Certificate(newId(), student.id, course.id);
        db.getCertificates().add(cert);
        new NotificationService().notify(student.id, "Certificate issued for " + course.title + ". ID: " + cert.id);
        return "Congratulations! Certificate issued. ID: " + cert.id;
    }

    private String newId() {
        while (true) {
            StringBuilder id = new StringBuilder("CERT-" + LocalDate.now().getYear() + "-");
            for (int i = 0; i < 6; i++) id.append(CHARS.charAt(random.nextInt(CHARS.length())));
            if (verify(id.toString()) == null) return id.toString();
        }
    }

    public void print(Certificate cert) {
        Course course = courseService.findCourse(cert.courseId);
        System.out.println("\n+--------------------------------------------------+");
        System.out.println("|            CERTIFICATE OF COMPLETION             |");
        System.out.println("+--------------------------------------------------+");
        System.out.println("  Awarded to : " + authService.nameOf(cert.studentId));
        System.out.println("  Course     : " + (course == null ? "(removed course)" : course.title));
        System.out.println("  Issued on  : " + cert.issuedOn);
        System.out.println("  Certificate ID: " + cert.id);
        System.out.println("+--------------------------------------------------+");
    }
}

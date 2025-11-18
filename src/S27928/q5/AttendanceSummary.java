package S27928.q5;

import java.time.LocalDate;

public class AttendanceSummary extends LeaveRequest{
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;
    private int totalSessions;

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate,
            String institutionName, String instCode, String address,
            String departmentName, String departmentHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, String studentID, int age,
            LocalDate sessionDate, String topic,
            String recordStudentID, int sessionID, String status,
            LocalDate requestDate, String reason, boolean approved,
            LocalDate reportDate, int totalPresent, int totalAbsent, int totalSessions) {
        super(id, createdDate, updatedDate, institutionName, instCode, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, recordStudentID, sessionID, status,
                requestDate, reason, approved);
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
        this.totalSessions = totalSessions;
    }

    public double generateSummary() {
        if (totalSessions == 0)
            return 0.0;
        return (totalPresent * 100.0) / totalSessions;
    }

    public void displaySummary() {
        System.out.println("\n========== ATTENDANCE SUMMARY ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Report ID: " + getId());
        System.out.println("\n--- Institution Information ---");
        System.out.println("Institution: " + getInstitutionName());
        System.out.println("Code: " + getCode());
        System.out.println("Address: " + getAddress());
        System.out.println("\n--- Department Information ---");
        System.out.println("Department: " + getDepartmentName());
        System.out.println("Department Head: " + getDepartmentHead());
        System.out.println("\n--- Course Information ---");
        System.out.println("Course: " + getCourseName());
        System.out.println("Code: " + getCourseCode());
        System.out.println("Credits: " + getCredits());
        System.out.println("\n--- Instructor Information ---");
        System.out.println("Instructor: " + getInstructorName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("\n--- Student Information ---");
        System.out.println("Student: " + getStudentName());
        System.out.println("Student ID: " + getStudentID());
        System.out.println("Age: " + getAge());
        System.out.println("\n--- Class Session ---");
        System.out.println("Session Date: " + getSessionDate());
        System.out.println("Topic: " + getTopic());
        System.out.println("\n--- Attendance Record ---");
        System.out.println("Record Student ID: " + getRecordStudentID());
        System.out.println("Session ID: " + getSessionID());
        System.out.println("Status: " + getStatus());
        System.out.println("\n--- Leave Request ---");
        System.out.println("Request Date: " + getRequestDate());
        System.out.println("Reason: " + getReason());
        System.out.println("Approved: " + (isApproved() ? "Yes" : "No"));
        System.out.println("\n--- Summary Statistics ---");
        System.out.println("Total Sessions: " + totalSessions);
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.println("Attendance Percentage: " + String.format("%.2f", generateSummary()) + "%");
        System.out.println("========================================\n");
    }
}
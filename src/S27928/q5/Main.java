package S27928.q5;

import java.time.LocalDate;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: 27928 ");

        try {
            System.out.println("=== ATTENDANCE MANAGEMENT SYSTEM ===\n");

            System.out.print("Enter Record ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Institution Name: ");
            String institutionName = sc.nextLine();
            System.out.print("Enter Institution Code (>= 3 chars): ");
            String code = sc.nextLine();
            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Department Name: ");
            String deptName = sc.nextLine();
            System.out.print("Enter Department Head: ");
            String deptHead = sc.nextLine();

            System.out.print("Enter Course Name: ");
            String courseName = sc.nextLine();
            System.out.print("Enter Course Code: ");
            String courseCode = sc.nextLine();
            System.out.print("Enter Credits: ");
            int credits = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Instructor Name: ");
            String instructorName = sc.nextLine();
            System.out.print("Enter Instructor Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Instructor Phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.print("Enter Student Name: ");
            String studentName = sc.nextLine();
            System.out.print("Enter Student ID: ");
            String studentID = sc.nextLine();
            System.out.print("Enter Student Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Session Topic: ");
            String topic = sc.nextLine();

            System.out.print("Enter Record Student ID: ");
            String recordStudentID = sc.nextLine();
            System.out.print("Enter Session ID: ");
            int sessionID = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Attendance Status (Present/Absent): ");
            String status = sc.nextLine();

            System.out.print("Enter Leave Reason: ");
            String reason = sc.nextLine();
            System.out.print("Is Leave Approved? (true/false): ");
            boolean approved = sc.nextBoolean();

            System.out.print("Enter Total Present: ");
            int totalPresent = sc.nextInt();
            System.out.print("Enter Total Absent: ");
            int totalAbsent = sc.nextInt();
            System.out.print("Enter Total Sessions: ");
            int totalSessions = sc.nextInt();

            LocalDate today = LocalDate.now();

            AttendanceSummary summary = new AttendanceSummary(
                    id, today, today, institutionName, code, address,
                    deptName, deptHead, courseName, courseCode, credits,
                    instructorName, email, phone, studentName, studentID, age,
                    today, topic, recordStudentID, sessionID, status,
                    today, reason, approved, today, totalPresent, totalAbsent, totalSessions);

            summary.displaySummary();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
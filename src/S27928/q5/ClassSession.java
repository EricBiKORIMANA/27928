package S27928.q5;

import java.time.LocalDate;

public class ClassSession extends Student{
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, LocalDate createdDate, LocalDate updatedDate,
            String institutionName, String instCode, String address,
            String departmentName, String departmentHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, String studentID, int age,
            LocalDate sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, instCode, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age);
        if (sessionDate == null || topic == null)
            throw new IllegalArgumentException("Session data cannot be null");
        this.sessionDate = sessionDate;
        this.topic = topic;
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public String getTopic() {
        return topic;
    }
}
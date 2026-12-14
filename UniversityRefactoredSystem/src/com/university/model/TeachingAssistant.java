package com.university.model;

import com.university.interfaces.StipendReceivable;

/**
 * Multilevel chain: UniversityMember -> AcademicStudent -> GraduateStudent -> TeachingAssistant.
 * A TA is a graduate student, so unit load, tuition rate, lab/library fee, thesis topic,
 * enrollment, tuition assessment, research grant and clearance are all inherited.
 * Tuition billing and the payroll stipend are kept as two separate concerns.
 */
public class TeachingAssistant extends GraduateStudent implements StipendReceivable {
    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String thesisTopic, String assignedCourse) {
        super(id, fullName, thesisTopic);
        setAssignedCourse(assignedCourse);
    }

    public String getAssignedCourse() {
        return assignedCourse;
    }

    public void setAssignedCourse(String assignedCourse) {
        if (assignedCourse == null || assignedCourse.trim().isEmpty()) {
            throw new IllegalArgumentException("Assigned course cannot be blank.");
        }
        this.assignedCourse = assignedCourse.trim();
    }

    @Override
    public double getMonthlyStipend() {
        return monthlyStipend;
    }

    @Override
    public void setMonthlyStipend(double monthlyStipend) {
        if (monthlyStipend < 0) {
            throw new IllegalArgumentException("Monthly stipend cannot be negative.");
        }
        this.monthlyStipend = monthlyStipend;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse
                + " | Thesis: " + getThesisTopic());
    }

    @Override
    public void increaseStipend(double rate) {
        if (rate < 0.0 || rate > 1.0) {
            System.out.println("[ERROR] Stipend adjustment rate must be between 0.0 and 1.0.");
            return;
        }
        this.monthlyStipend += (this.monthlyStipend * rate);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + this.monthlyStipend);
    }

    @Override
    public void issueOfficialRecord() {
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Thesis: " + getThesisTopic());
        System.out.println("Enrolled: " + getCourses());
        System.out.println("Tuition Balance (billing): PHP " + getBalance());
        System.out.println("Monthly Stipend (payroll, separate): PHP " + monthlyStipend);
    }

    @Override
    protected String getRoleTag() {
        return "[TA]";
    }

    @Override
    protected String getDetailSummary() {
        return "Assisting: " + assignedCourse + " | Thesis: " + getThesisTopic();
    }
}

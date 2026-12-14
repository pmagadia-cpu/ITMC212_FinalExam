package com.university.model;

import com.university.interfaces.FlatGrantEligible;

public class GraduateStudent extends AcademicStudent implements FlatGrantEligible {
    private static final int MAX_UNITS = 12;
    private static final double RATE_PER_UNIT = 2800.0;
    private static final double LAB_AND_LIBRARY_FEE = 6000.0;

    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        setThesisTopic(thesisTopic);
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    public void setThesisTopic(String thesisTopic) {
        if (thesisTopic == null || thesisTopic.trim().isEmpty()) {
            throw new IllegalArgumentException("Thesis topic cannot be blank.");
        }
        this.thesisTopic = thesisTopic.trim();
    }

    public double getResearchGrant() {
        return researchGrant;
    }

    @Override
    protected int getMaxUnitLoad() {
        return MAX_UNITS;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

    protected double computeGrossTuition() {
        return (getTotalUnits() * RATE_PER_UNIT) + LAB_AND_LIBRARY_FEE;
    }

    @Override
    public double calculateAssessment() {
        double gross = computeGrossTuition();
        double net = Math.max(0.0, gross - researchGrant);
        setBalance(net);
        return getBalance();
    }

    @Override
    public void applyFlatGrant(double flatAmount) {
        if (flatAmount < 0.0) {
            System.out.println("[ERROR] Research grant cannot be negative.");
            return;
        }
        this.researchGrant = flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + getFullName());
    }

    @Override
    public String getFlatGrantPrompt() {
        return "Enter flat research grant in PHP: ";
    }

    @Override
    public void issueOfficialRecord() {
        System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    protected String getRoleTag() {
        return "[GRAD]";
    }

    @Override
    protected String getDetailSummary() {
        return "Thesis: " + thesisTopic;
    }
}

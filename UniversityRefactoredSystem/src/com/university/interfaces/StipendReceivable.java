package com.university.interfaces;

/** Capability: payroll stipend. Kept separate from tuition billing. */
public interface StipendReceivable {
    double getMonthlyStipend();
    void setMonthlyStipend(double monthlyStipend);
    void increaseStipend(double rate);
}

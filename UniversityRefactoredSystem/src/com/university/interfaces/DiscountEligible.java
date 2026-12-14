package com.university.interfaces;

/** Capability: a percentage-based discount (rate between 0.0 and 1.0). */
public interface DiscountEligible {
    void applyDiscount(double rate);
    String getDiscountPrompt();
}

package com.university.interfaces;

/** Capability: a flat currency grant (PHP amount, never a percentage). */
public interface FlatGrantEligible {
    void applyFlatGrant(double amount);
    String getFlatGrantPrompt();
}

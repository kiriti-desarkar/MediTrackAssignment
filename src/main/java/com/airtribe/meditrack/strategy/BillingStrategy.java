package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Bill;

/**
 * Strategy pattern interface for different billing strategies.
 * Demonstrates Strategy design pattern.
 */
public interface BillingStrategy {
    /**
     * Calculate final amount based on strategy
     */
    double calculateTotal(Bill bill);

    /**
     * Get strategy description
     */
    String getDescription();
}

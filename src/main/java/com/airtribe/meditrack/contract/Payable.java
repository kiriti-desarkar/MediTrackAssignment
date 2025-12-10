package com.airtribe.meditrack.contract;

import com.airtribe.meditrack.entity.Bill;

/**
 * Interface for entities that can generate bills.
 * Demonstrates interface with default methods.
 */
public interface Payable {
    /**
     * Generate a bill for this payable entity
     */
    Bill generateBill();

    /**
     * Default method to check if payment is required
     */
    default boolean requiresPayment() {
        Bill bill = generateBill();
        return bill != null && bill.getTotal() > 0;
    }

    /**
     * Default method to get payment amount
     */
    default double getPaymentAmount() {
        Bill bill = generateBill();
        return bill != null ? bill.getTotal() : 0.0;
    }
}

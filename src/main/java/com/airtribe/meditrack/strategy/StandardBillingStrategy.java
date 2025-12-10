package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Bill;

/**
 * Standard billing strategy - uses default bill calculation
 */
public class StandardBillingStrategy implements BillingStrategy {

    @Override
    public double calculateTotal(Bill bill) {
        return bill.getTotal();
    }

    @Override
    public String getDescription() {
        return "Standard Billing (Subtotal + Tax)";
    }
}

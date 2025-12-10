package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Bill;

/**
 * Insurance billing strategy - applies insurance discount
 */
public class InsuranceBillingStrategy implements BillingStrategy {
    private static final double INSURANCE_COVERAGE = 0.70; // Insurance covers 70%

    @Override
    public double calculateTotal(Bill bill) {
        double total = bill.getTotal();
        return total * (1 - INSURANCE_COVERAGE); // Patient pays 30%
    }

    @Override
    public String getDescription() {
        return "Insurance Billing (70% covered by insurance)";
    }
}

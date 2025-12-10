package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Bill;

/**
 * Discount billing strategy - applies percentage discount
 */
public class DiscountBillingStrategy implements BillingStrategy {
    private final double discountPercentage;

    public DiscountBillingStrategy(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculateTotal(Bill bill) {
        double total = bill.getTotal();
        return total * (1 - discountPercentage / 100);
    }

    @Override
    public String getDescription() {
        return String.format("Discount Billing (%.0f%% off)", discountPercentage);
    }
}

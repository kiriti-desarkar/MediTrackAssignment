package com.airtribe.meditrack.factory;

import com.airtribe.meditrack.entity.Bill;

/**
 * Factory pattern for creating different types of bills.
 * Demonstrates Factory design pattern.
 */
public class BillFactory {

    public enum BillType {
        STANDARD,
        INSURANCE,
        EMERGENCY
    }

    /**
     * Create a bill based on type
     */
    public static Bill createBill(String id, String appointmentId, BillType type) {
        switch (type) {
            case STANDARD:
                return new Bill(id, appointmentId);
            case INSURANCE:
                return new InsuranceBill(id, appointmentId);
            case EMERGENCY:
                return new EmergencyBill(id, appointmentId);
            default:
                return new Bill(id, appointmentId);
        }
    }

    /**
     * Insurance bill with different tax calculation
     */
    static class InsuranceBill extends Bill {
        private static final double INSURANCE_DISCOUNT = 0.20; // 20% discount

        public InsuranceBill(String id, String appointmentId) {
            super(id, appointmentId);
        }

        @Override
        public double getTotal() {
            double subtotal = getSubtotal();
            double discounted = subtotal * (1 - INSURANCE_DISCOUNT);
            return discounted + (discounted * 0.05); // Lower tax for insurance
        }

        @Override
        public String toString() {
            return String.format("InsuranceBill[id=%s,appointment=%s,subtotal=%.2f,discount=%.2f,total=%.2f]",
                    getId(), getAppointmentId(), getSubtotal(), getSubtotal() * INSURANCE_DISCOUNT, getTotal());
        }
    }

    /**
     * Emergency bill with surcharge
     */
    static class EmergencyBill extends Bill {
        private static final double EMERGENCY_SURCHARGE = 0.50; // 50% surcharge

        public EmergencyBill(String id, String appointmentId) {
            super(id, appointmentId);
        }

        @Override
        public double getTotal() {
            double subtotal = getSubtotal();
            double withSurcharge = subtotal * (1 + EMERGENCY_SURCHARGE);
            return withSurcharge + getTax();
        }

        @Override
        public String toString() {
            return String.format("EmergencyBill[id=%s,appointment=%s,subtotal=%.2f,surcharge=%.2f,total=%.2f]",
                    getId(), getAppointmentId(), getSubtotal(), getSubtotal() * EMERGENCY_SURCHARGE, getTotal());
        }
    }
}

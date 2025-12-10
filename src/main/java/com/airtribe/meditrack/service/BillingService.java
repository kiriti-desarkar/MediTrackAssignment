package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.factory.BillFactory;
import com.airtribe.meditrack.strategy.BillingStrategy;
import com.airtribe.meditrack.strategy.StandardBillingStrategy;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.DataStore;

import java.util.List;

/**
 * Service for billing operations.
 * Demonstrates Factory and Strategy patterns.
 */
public class BillingService {
    private final DataStore<Bill> billStore = new DataStore<>();
    private BillingStrategy billingStrategy = new StandardBillingStrategy();

    /**
     * Create a bill for an appointment
     */
    public Bill createBill(Appointment appointment, Doctor doctor, BillFactory.BillType billType) {
        String billId = IdGenerator.nextId("B");
        Bill bill = BillFactory.createBill(billId, appointment.getId(), billType);

        // Add consultation fee
        bill.addItem("Consultation Fee - " + doctor.getName(), doctor.getFee());

        billStore.save(billId, bill);
        return bill;
    }

    /**
     * Add item to existing bill
     */
    public void addBillItem(String billId, String description, double amount) {
        billStore.findById(billId).ifPresent(bill -> {
            bill.addItem(description, amount);
        });
    }

    /**
     * Set billing strategy
     */
    public void setBillingStrategy(BillingStrategy strategy) {
        this.billingStrategy = strategy;
    }

    /**
     * Calculate final amount using current strategy
     */
    public double calculateFinalAmount(String billId) {
        return billStore.findById(billId)
                .map(billingStrategy::calculateTotal)
                .orElse(0.0);
    }

    /**
     * Get bill by ID
     */
    public Bill getBill(String billId) {
        return billStore.findById(billId).orElse(null);
    }

    /**
     * List all bills
     */
    public List<Bill> listAll() {
        return billStore.findAll();
    }

    /**
     * Get current billing strategy description
     */
    public String getStrategyDescription() {
        return billingStrategy.getDescription();
    }
}

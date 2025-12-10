package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Bill {
    private final String id;
    private final String appointmentId;
    private final Map<String, Double> items = new LinkedHashMap<>();

    public Bill(String id, String appointmentId) {
        this.id = id;
        this.appointmentId = appointmentId;
    }

    public String getId() {
        return id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void addItem(String desc, double amount) {
        items.put(desc, amount);
    }

    public Map<String, Double> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public double getSubtotal() {
        return items.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public double getTax() {
        return getSubtotal() * Constants.TAX_RATE;
    }

    public double getTotal() {
        return getSubtotal() + getTax();
    }

    @Override
    public String toString() {
        return String.format("Bill[id=%s,appointment=%s,subtotal=%.2f,tax=%.2f,total=%.2f]", id, appointmentId, getSubtotal(), getTax(), getTotal());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bill)) return false;
        return Objects.equals(id, ((Bill) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


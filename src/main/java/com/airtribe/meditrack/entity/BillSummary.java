package com.airtribe.meditrack.entity;

public final class BillSummary {
    private final String billId;
    private final String appointmentId;
    private final double total;

    public BillSummary(String billId, String appointmentId, double total) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.total = total;
    }

    public String getBillId() {
        return billId;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return String.format("BillSummary[billId=%s,appointmentId=%s,total=%.2f]", billId, appointmentId, total);
    }
}


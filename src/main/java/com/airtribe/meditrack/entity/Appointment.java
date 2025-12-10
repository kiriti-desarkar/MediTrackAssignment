package com.airtribe.meditrack.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class Appointment implements Cloneable {
    private final String id;
    private final String doctorId;
    private final String patientId;
    private LocalDateTime slot;
    private AppointmentStatus status;

    public Appointment(String id, String doctorId, String patientId, LocalDateTime slot) {
        this.id = id;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.slot = slot;
        this.status = AppointmentStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getPatientId() {
        return patientId;
    }

    public LocalDateTime getSlot() {
        return slot;
    }

    public LocalDateTime getDateTime() {
        return slot;
    }

    public void setSlot(LocalDateTime slot) {
        this.slot = slot;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public Appointment clone() {
        try {
            Appointment c = (Appointment) super.clone();
            c.slot = LocalDateTime.of(slot.toLocalDate(), slot.toLocalTime());
            return c;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return String.format("Appointment[id=%s,doctor=%s,patient=%s,slot=%s,status=%s]", id, doctorId, patientId, slot,
                status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Appointment))
            return false;
        return Objects.equals(id, ((Appointment) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

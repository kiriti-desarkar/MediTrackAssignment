package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;

/**
 * Observer interface for appointment notifications.
 * Demonstrates Observer design pattern.
 */
public interface AppointmentObserver {
    /**
     * Called when an appointment is created
     */
    void onAppointmentCreated(Appointment appointment);

    /**
     * Called when an appointment is cancelled
     */
    void onAppointmentCancelled(Appointment appointment);

    /**
     * Called when an appointment is updated
     */
    void onAppointmentUpdated(Appointment appointment);
}

package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;
import java.time.format.DateTimeFormatter;

/**
 * Console notification observer for appointments.
 * Prints notifications to console when appointments change.
 */
public class ConsoleNotificationObserver implements AppointmentObserver {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Override
    public void onAppointmentCreated(Appointment appointment) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║          APPOINTMENT CREATED NOTIFICATION              ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ Appointment ID: %-38s ║%n", appointment.getId());
        System.out.printf("║ Doctor ID:      %-38s ║%n", appointment.getDoctorId());
        System.out.printf("║ Patient ID:     %-38s ║%n", appointment.getPatientId());
        System.out.printf("║ Date & Time:    %-38s ║%n", appointment.getDateTime().format(FORMATTER));
        System.out.printf("║ Status:         %-38s ║%n", appointment.getStatus());
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    @Override
    public void onAppointmentCancelled(Appointment appointment) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║          APPOINTMENT CANCELLED NOTIFICATION            ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ Appointment ID: %-38s ║%n", appointment.getId());
        System.out.printf("║ Status:         %-38s ║%n", appointment.getStatus());
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    @Override
    public void onAppointmentUpdated(Appointment appointment) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║          APPOINTMENT UPDATED NOTIFICATION              ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ Appointment ID: %-38s ║%n", appointment.getId());
        System.out.printf("║ New Status:     %-38s ║%n", appointment.getStatus());
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }
}

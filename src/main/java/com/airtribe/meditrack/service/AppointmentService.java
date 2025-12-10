package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.observer.AppointmentObserver;
import com.airtribe.meditrack.constants.Constants;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Service for appointment management.
 * Demonstrates Observer pattern and streams/lambdas for analytics.
 */
public class AppointmentService {
    private final DataStore<Appointment> store = new DataStore<>();
    private final List<AppointmentObserver> observers = new ArrayList<>();

    /**
     * Add an observer
     */
    public void addObserver(AppointmentObserver observer) {
        observers.add(observer);
    }

    /**
     * Remove an observer
     */
    public void removeObserver(AppointmentObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notify all observers of appointment creation
     */
    private void notifyCreated(Appointment appointment) {
        for (AppointmentObserver observer : observers) {
            observer.onAppointmentCreated(appointment);
        }
    }

    /**
     * Notify all observers of appointment cancellation
     */
    private void notifyCancelled(Appointment appointment) {
        for (AppointmentObserver observer : observers) {
            observer.onAppointmentCancelled(appointment);
        }
    }

    /**
     * Notify all observers of appointment update
     */
    private void notifyUpdated(Appointment appointment) {
        for (AppointmentObserver observer : observers) {
            observer.onAppointmentUpdated(appointment);
        }
    }

    public void create(Appointment a) {
        store.save(a.getId(), a);
        notifyCreated(a);
    }

    public Appointment findById(String id) {
        return store.findById(id).orElse(null);
    }

    public List<Appointment> listAll() {
        return store.findAll();
    }

    public void cancel(String id) {
        Appointment a = store.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("appointment not found: " + id));
        a.setStatus(AppointmentStatus.CANCELLED);
        store.save(id, a);
        notifyCancelled(a);
    }

    public void updateStatus(String id, AppointmentStatus status) {
        Appointment a = store.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("appointment not found: " + id));
        a.setStatus(status);
        store.save(id, a);
        notifyUpdated(a);
    }

    public List<Appointment> findByDoctorId(String doctorId) {
        return store.findAll().stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .collect(Collectors.toList());
    }

    public List<Appointment> findByPatientId(String patientId) {
        return store.findAll().stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }

    /**
     * Get appointments per doctor (streams & lambdas analytics)
     */
    public Map<String, Long> getAppointmentsPerDoctor() {
        return store.findAll().stream()
                .collect(Collectors.groupingBy(
                        Appointment::getDoctorId,
                        Collectors.counting()));
    }

    /**
     * Get appointments by status (streams & lambdas)
     */
    public Map<AppointmentStatus, Long> getAppointmentsByStatus() {
        return store.findAll().stream()
                .collect(Collectors.groupingBy(
                        Appointment::getStatus,
                        Collectors.counting()));
    }

    /**
     * Count appointments for a specific doctor
     */
    public long countAppointmentsForDoctor(String doctorId) {
        return store.findAll().stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .count();
    }

    /**
     * Save appointments to CSV
     */
    public void saveToCSV() throws IOException {
        CSVUtil.saveAppointments(store.findAll(), Constants.APPOINTMENTS_CSV);
        System.out.println("Appointments saved to CSV: " + Constants.APPOINTMENTS_CSV);
    }

    /**
     * Load appointments from CSV
     */
    public void loadFromCSV() throws IOException {
        List<Appointment> appointments = CSVUtil.loadAppointments(Constants.APPOINTMENTS_CSV);
        for (Appointment a : appointments) {
            store.save(a.getId(), a);
        }
        System.out.println("Loaded " + appointments.size() + " appointments from CSV");
    }
}

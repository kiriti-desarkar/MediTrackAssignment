package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.*;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for CSV file operations with try-with-resources.
 * Demonstrates file I/O, exception handling, and String.split() usage.
 */
public final class CSVUtil {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private CSVUtil() {
        // Utility class - prevent instantiation
    }

    /**
     * Save doctors to CSV file
     */
    public static void saveDoctors(List<Doctor> doctors, String filePath) throws IOException {
        File file = new File(filePath);
        file.getParentFile().mkdirs(); // Create directories if needed

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            // Write header
            writer.write("id,name,age,specialization,fee");
            writer.newLine();

            // Write data
            for (Doctor d : doctors) {
                String line = String.format("%s,%s,%d,%s,%.2f",
                        d.getId(),
                        d.getName(),
                        d.getAge(),
                        d.getSpecialization().name(),
                        d.getFee());
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Load doctors from CSV file
     */
    public static List<Doctor> loadDoctors(String filePath) throws IOException {
        List<Doctor> doctors = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return doctors; // Return empty list if file doesn't exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String id = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    Specialization spec = Specialization.valueOf(parts[3]);
                    double fee = Double.parseDouble(parts[4]);

                    doctors.add(new Doctor(id, name, age, spec, fee));
                }
            }
        }
        return doctors;
    }

    /**
     * Save patients to CSV file
     */
    public static void savePatients(List<Patient> patients, String filePath) throws IOException {
        File file = new File(filePath);
        file.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("id,name,age,contact,medicalHistory");
            writer.newLine();

            for (Patient p : patients) {
                String history = String.join(";", p.getMedicalHistory());
                String line = String.format("%s,%s,%d,%s,%s",
                        p.getId(),
                        p.getName(),
                        p.getAge(),
                        p.getContact(),
                        history);
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Load patients from CSV file
     */
    public static List<Patient> loadPatients(String filePath) throws IOException {
        List<Patient> patients = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return patients;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String id = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String contact = parts[3];

                    Patient patient = new Patient(id, name, age, contact);

                    // Add medical history if present
                    if (parts.length > 4 && !parts[4].isEmpty()) {
                        String[] history = parts[4].split(";");
                        for (String entry : history) {
                            if (!entry.trim().isEmpty()) {
                                patient.addMedicalHistory(entry);
                            }
                        }
                    }
                    patients.add(patient);
                }
            }
        }
        return patients;
    }

    /**
     * Save appointments to CSV file
     */
    public static void saveAppointments(List<Appointment> appointments, String filePath) throws IOException {
        File file = new File(filePath);
        file.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("id,doctorId,patientId,dateTime,status");
            writer.newLine();

            for (Appointment a : appointments) {
                String line = String.format("%s,%s,%s,%s,%s",
                        a.getId(),
                        a.getDoctorId(),
                        a.getPatientId(),
                        a.getDateTime().format(DATE_FORMATTER),
                        a.getStatus().name());
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Load appointments from CSV file
     */
    public static List<Appointment> loadAppointments(String filePath) throws IOException {
        List<Appointment> appointments = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return appointments;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String id = parts[0];
                    String doctorId = parts[1];
                    String patientId = parts[2];
                    LocalDateTime dateTime = LocalDateTime.parse(parts[3], DATE_FORMATTER);
                    AppointmentStatus status = AppointmentStatus.valueOf(parts[4]);

                    Appointment appointment = new Appointment(id, doctorId, patientId, dateTime);
                    appointment.setStatus(status);
                    appointments.add(appointment);
                }
            }
        }
        return appointments;
    }
}

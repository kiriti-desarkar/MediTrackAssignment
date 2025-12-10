package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.entity.Appointment;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * AI Helper for rule-based doctor recommendations and appointment slot
 * suggestions.
 * Demonstrates advanced collections usage and business logic.
 */
public final class AIHelper {

    // Symptom to specialization mapping
    private static final Map<String, Specialization> SYMPTOM_MAP = new HashMap<>();

    static {
        // Initialize symptom mappings
        SYMPTOM_MAP.put("chest pain", Specialization.CARDIOLOGY);
        SYMPTOM_MAP.put("heart", Specialization.CARDIOLOGY);
        SYMPTOM_MAP.put("cardiac", Specialization.CARDIOLOGY);
        SYMPTOM_MAP.put("skin", Specialization.DERMATOLOGY);
        SYMPTOM_MAP.put("rash", Specialization.DERMATOLOGY);
        SYMPTOM_MAP.put("acne", Specialization.DERMATOLOGY);
        SYMPTOM_MAP.put("headache", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("seizure", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("brain", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("child", Specialization.PEDIATRICS);
        SYMPTOM_MAP.put("infant", Specialization.PEDIATRICS);
        SYMPTOM_MAP.put("baby", Specialization.PEDIATRICS);
    }

    private AIHelper() {
        // Utility class
    }

    /**
     * Recommend doctors based on symptoms using rule-based AI
     */
    public static List<Doctor> recommendDoctors(String symptoms, List<Doctor> allDoctors) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String lowerSymptoms = symptoms.toLowerCase();

        // Find matching specialization
        Specialization recommendedSpec = null;
        for (Map.Entry<String, Specialization> entry : SYMPTOM_MAP.entrySet()) {
            if (lowerSymptoms.contains(entry.getKey())) {
                recommendedSpec = entry.getValue();
                break;
            }
        }

        // If no specific match, recommend general practitioners
        if (recommendedSpec == null) {
            recommendedSpec = Specialization.GENERAL;
        }

        // Filter doctors by specialization and sort by fee
        final Specialization finalSpec = recommendedSpec;
        return allDoctors.stream()
                .filter(d -> d.getSpecialization() == finalSpec)
                .sorted(Comparator.comparingDouble(Doctor::getFee))
                .collect(Collectors.toList());
    }

    /**
     * Auto-suggest available appointment slots for a doctor
     */
    public static List<LocalDateTime> suggestSlots(String doctorId,
            List<Appointment> existingAppointments,
            LocalDateTime startDate,
            int daysAhead) {
        List<LocalDateTime> suggestions = new ArrayList<>();

        // Get existing appointment times for this doctor
        Set<LocalDateTime> bookedSlots = existingAppointments.stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .map(Appointment::getDateTime)
                .collect(Collectors.toSet());

        // Generate slots for next N days (9 AM to 5 PM, hourly)
        LocalDateTime current = startDate.withHour(9).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endDate = startDate.plusDays(daysAhead);

        while (current.isBefore(endDate)) {
            LocalTime time = current.toLocalTime();

            // Only suggest slots during working hours (9 AM - 5 PM)
            if (time.getHour() >= 9 && time.getHour() < 17) {
                // Check if slot is not already booked
                if (!bookedSlots.contains(current)) {
                    suggestions.add(current);
                }
            }

            current = current.plusHours(1);

            // Move to next day at 9 AM if past 5 PM
            if (current.toLocalTime().getHour() >= 17) {
                current = current.plusDays(1).withHour(9).withMinute(0);
            }
        }

        return suggestions;
    }

    /**
     * Calculate doctor availability score (0-100)
     */
    public static int calculateAvailabilityScore(String doctorId,
            List<Appointment> appointments,
            int daysToCheck) {
        long bookedSlots = appointments.stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .filter(a -> a.getDateTime().isAfter(LocalDateTime.now()))
                .filter(a -> a.getDateTime().isBefore(LocalDateTime.now().plusDays(daysToCheck)))
                .count();

        // Assume 8 slots per day (9 AM - 5 PM)
        int totalSlots = daysToCheck * 8;
        int availableSlots = totalSlots - (int) bookedSlots;

        return (int) ((availableSlots * 100.0) / totalSlots);
    }

    /**
     * Get best doctor recommendation considering both specialization and
     * availability
     */
    public static Doctor getBestRecommendation(String symptoms,
            List<Doctor> allDoctors,
            List<Appointment> appointments) {
        List<Doctor> recommended = recommendDoctors(symptoms, allDoctors);

        if (recommended.isEmpty()) {
            return null;
        }

        // Score doctors by availability and fee
        return recommended.stream()
                .max(Comparator.comparingInt(
                        d -> calculateAvailabilityScore(d.getId(), appointments, 7) - (int) (d.getFee() / 10)))
                .orElse(recommended.get(0));
    }
}

package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.contract.Searchable;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;

/**
 * Service for doctor management.
 * Demonstrates Searchable interface and streams/lambdas for analytics.
 */
public class DoctorService implements Searchable<Doctor> {
    private final DataStore<Doctor> store = new DataStore<>();

    public void addDoctor(Doctor d) {
        store.save(d.getId(), d);
    }

    public List<Doctor> listAll() {
        return store.findAll();
    }

    @Override
    public List<Doctor> searchByName(String name) {
        return store.findAll().stream()
                .filter(d -> d.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Filter doctors by specialization (streams & lambdas)
     */
    public List<Doctor> filterBySpecialization(Specialization s) {
        return store.findAll().stream()
                .filter(d -> d.getSpecialization() == s)
                .collect(Collectors.toList());
    }

    /**
     * Get average consultation fee (streams & lambdas)
     */
    public double getAverageFee() {
        return store.findAll().stream()
                .mapToDouble(Doctor::getFee)
                .average()
                .orElse(0.0);
    }

    /**
     * Get average fee by specialization (streams & lambdas)
     */
    public double getAverageFeeBySpecialization(Specialization spec) {
        return store.findAll().stream()
                .filter(d -> d.getSpecialization() == spec)
                .mapToDouble(Doctor::getFee)
                .average()
                .orElse(0.0);
    }

    /**
     * Get doctors sorted by fee (streams & lambdas)
     */
    public List<Doctor> getDoctorsSortedByFee(boolean ascending) {
        Comparator<Doctor> comparator = Comparator.comparingDouble(Doctor::getFee);
        if (!ascending) {
            comparator = comparator.reversed();
        }
        return store.findAll().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Get doctor count by specialization (streams & lambdas)
     */
    public Map<Specialization, Long> getDoctorCountBySpecialization() {
        return store.findAll().stream()
                .collect(Collectors.groupingBy(
                        Doctor::getSpecialization,
                        Collectors.counting()));
    }

    /**
     * Find most expensive doctor
     */
    public Doctor getMostExpensiveDoctor() {
        return store.findAll().stream()
                .max(Comparator.comparingDouble(Doctor::getFee))
                .orElse(null);
    }

    /**
     * Find cheapest doctor by specialization
     */
    public Doctor getCheapestDoctorBySpecialization(Specialization spec) {
        return store.findAll().stream()
                .filter(d -> d.getSpecialization() == spec)
                .min(Comparator.comparingDouble(Doctor::getFee))
                .orElse(null);
    }

    public boolean exists(String id) {
        return store.exists(id);
    }

    public Doctor findById(String id) {
        return store.findById(id).orElse(null);
    }
}

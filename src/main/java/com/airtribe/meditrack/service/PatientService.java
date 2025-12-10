package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.contract.Searchable;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for patient management.
 * Demonstrates method overloading and Searchable interface implementation.
 */
public class PatientService implements Searchable<Patient> {
    private final DataStore<Patient> store = new DataStore<>();

    public void addPatient(Patient p) {
        store.save(p.getId(), p);
    }

    public Patient findById(String id) {
        return store.findById(id).orElse(null);
    }

    public List<Patient> listAll() {
        return store.findAll();
    }

    @Override
    public List<Patient> searchByName(String name) {
        return store.findAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Method overloading - search patient by ID
     */
    public Patient searchPatient(String id) {
        return findById(id);
    }

    /**
     * Method overloading - search patient by name (returns list)
     */
    public List<Patient> searchPatient(String name, boolean byName) {
        return searchByName(name);
    }

    /**
     * Method overloading - search patient by age
     */
    public List<Patient> searchPatient(int age) {
        return searchByAge(age);
    }

    /**
     * Search by age
     */
    public List<Patient> searchByAge(int age) {
        return store.findAll().stream()
                .filter(p -> p.getAge() == age)
                .collect(Collectors.toList());
    }

    /**
     * Search by age range (streams & lambdas)
     */
    public List<Patient> searchByAgeRange(int minAge, int maxAge) {
        return store.findAll().stream()
                .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    /**
     * Get average age of all patients (streams & lambdas)
     */
    public double getAverageAge() {
        return store.findAll().stream()
                .mapToInt(Patient::getAge)
                .average()
                .orElse(0.0);
    }

    /**
     * Count patients by age group (streams & lambdas)
     */
    public long countByAgeGroup(int minAge, int maxAge) {
        return store.findAll().stream()
                .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
                .count();
    }

    public boolean exists(String id) {
        return store.exists(id);
    }
}

package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Patient extends Person implements Cloneable {
    private String contact;
    private List<String> medicalHistory = new ArrayList<>();

    public Patient(String id, String name, int age, String contact) {
        super(id, name, age);
        if (!Validator.isNonEmpty(contact)) throw new InvalidDataException("contact required");
        this.contact = contact;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (!Validator.isNonEmpty(contact)) throw new InvalidDataException("contact required");
        this.contact = contact;
    }

    public List<String> getMedicalHistory() {
        return new ArrayList<>(medicalHistory);
    }

    public void addMedicalHistory(String entry) {
        if (!Validator.isNonEmpty(entry)) throw new InvalidDataException("history entry required");
        medicalHistory.add(entry);
    }

    @Override
    public Patient clone() {
        try {
            Patient copy = (Patient) super.clone();
            // deep copy mutable list
            copy.medicalHistory = new ArrayList<>(this.medicalHistory);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return String.format("Patient[id=%s,name=%s,contact=%s]", id, getName(), contact);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient)) return false;
        return Objects.equals(id, ((Patient) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


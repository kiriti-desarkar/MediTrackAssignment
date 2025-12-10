package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.Validator;
import com.airtribe.meditrack.exception.InvalidDataException;

public class Doctor extends Person {
    private Specialization specialization;
    private double fee;

    public Doctor(String id, String name, int age, Specialization specialization, double fee) {
        super(id, name, age);
        if (specialization == null) throw new InvalidDataException("specialization required");
        Validator.validateFee(fee);
        this.specialization = specialization;
        this.fee = fee;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        if (specialization == null) throw new InvalidDataException("specialization required");
        this.specialization = specialization;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        Validator.validateFee(fee);
        this.fee = fee;
    }

    @Override
    public String toString() {
        return String.format("Doctor[id=%s,name=%s,specialization=%s,fee=%.2f]", id, getName(), specialization, fee);
    }
}


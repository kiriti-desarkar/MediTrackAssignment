package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("Running TestRunner demo...");
        DoctorService ds = new DoctorService();
        PatientService ps = new PatientService();
        AppointmentService as = new AppointmentService();

        Doctor d = new Doctor(IdGenerator.nextId("D"), "Dr. Test", 40, Specialization.DERMATOLOGY, 250.0);
        ds.addDoctor(d);

        Patient p = new Patient(IdGenerator.nextId("P"), "Jane", 28, "+1987654321");
        p.addMedicalHistory("Asthma");
        ps.addPatient(p);

        Appointment a = new Appointment(IdGenerator.nextId("A"), d.getId(), p.getId(), LocalDateTime.now().plusDays(1));
        as.create(a);

        System.out.println("Created doctor: " + d);
        System.out.println("Created patient: " + p);
        System.out.println("Created appointment: " + a);

        // clone demonstration
        Patient copy = p.clone();
        p.addMedicalHistory("New condition");
        System.out.println("Original history: " + p.getMedicalHistory());
        System.out.println("Cloned history: " + copy.getMedicalHistory());

        // list
        List<Appointment> apps = as.listAll();
        System.out.println("Appointments:"); apps.forEach(System.out::println);

        // cancel
        as.cancel(a.getId());
        System.out.println("After cancel: " + as.findById(a.getId()));

        // bill
        Bill bill = new Bill(IdGenerator.nextId("B"), a.getId());
        bill.addItem("Consultation", d.getFee());
        bill.addItem("Medicine", 50.0);
        System.out.println("Bill: " + bill);

        BillSummary summary = new BillSummary(bill.getId(), bill.getAppointmentId(), bill.getTotal());
        System.out.println("BillSummary (immutable): " + summary);

        System.out.println("TestRunner completed.");
    }
}


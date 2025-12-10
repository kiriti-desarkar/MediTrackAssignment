package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.*;
import com.airtribe.meditrack.observer.ConsoleNotificationObserver;
import com.airtribe.meditrack.factory.BillFactory;
import com.airtribe.meditrack.strategy.*;
import com.airtribe.meditrack.constants.Constants;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class for MediTrack.
 * Demonstrates command-line arguments, Observer pattern, and comprehensive
 * features.
 */
public class Main {
    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    private static final AppointmentService appointmentService = new AppointmentService();
    private static final BillingService billingService = new BillingService();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║              MediTrack v2.0 - Enhanced                 ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        // Register observer for appointment notifications
        appointmentService.addObserver(new ConsoleNotificationObserver());

        // Process command-line arguments
        boolean loadData = false;
        for (String arg : args) {
            if ("--loadData".equals(arg)) {
                loadData = true;
                System.out.println("[INFO] --loadData flag detected");
            }
        }

        // Load data from CSV if requested
        if (loadData) {
            loadDataFromCSV();
        } else {
            // Seed sample data
            seedSampleData();
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        createPatient(sc);
                        break;
                    case "2":
                        createDoctor(sc);
                        break;
                    case "3":
                        listPatients();
                        break;
                    case "4":
                        listDoctors();
                        break;
                    case "5":
                        createAppointment(sc);
                        break;
                    case "6":
                        listAppointments();
                        break;
                    case "7":
                        createBill(sc);
                        break;
                    case "8":
                        showAnalytics();
                        break;
                    case "9":
                        aiDoctorRecommendation(sc);
                        break;
                    case "10":
                        saveDataToCSV();
                        break;
                    case "11":
                        demonstratePatterns();
                        break;
                    case "99":
                        runDemo();
                        break;
                    case "0":
                        System.out.println("Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Unknown option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    MAIN MENU                           ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 1.  Create Patient                                     ║");
        System.out.println("║ 2.  Create Doctor                                      ║");
        System.out.println("║ 3.  List Patients                                      ║");
        System.out.println("║ 4.  List Doctors                                       ║");
        System.out.println("║ 5.  Create Appointment                                 ║");
        System.out.println("║ 6.  List Appointments                                  ║");
        System.out.println("║ 7.  Create Bill                                        ║");
        System.out.println("║ 8.  Show Analytics (Streams & Lambdas)                 ║");
        System.out.println("║ 9.  AI Doctor Recommendation                           ║");
        System.out.println("║ 10. Save Data to CSV                                   ║");
        System.out.println("║ 11. Demonstrate Design Patterns                        ║");
        System.out.println("║ 99. Run Demo Tests                                     ║");
        System.out.println("║ 0.  Exit                                               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.print("Choose: ");
    }

    private static void createPatient(Scanner sc) {
        System.out.print("name: ");
        String name = sc.nextLine();
        System.out.print("age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("contact: ");
        String contact = sc.nextLine();
        String id = IdGenerator.nextId("P");
        Patient p = new Patient(id, name, age, contact);
        patientService.addPatient(p);
        System.out.println("✓ Patient created: " + p);
    }

    private static void createDoctor(Scanner sc) {
        System.out.print("name: ");
        String name = sc.nextLine();
        System.out.print("age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("specialization (GENERAL,CARDIOLOGY,DERMATOLOGY,NEUROLOGY,PEDIATRICS): ");
        String s = sc.nextLine();
        Specialization spec = Specialization.valueOf(s.trim().toUpperCase());
        System.out.print("fee: ");
        double fee = Double.parseDouble(sc.nextLine());
        String id = IdGenerator.nextId("D");
        Doctor d = new Doctor(id, name, age, spec, fee);
        doctorService.addDoctor(d);
        System.out.println("✓ Doctor created: " + d);
    }

    private static void createAppointment(Scanner sc) {
        System.out.print("doctorId: ");
        String did = sc.nextLine();
        System.out.print("patientId: ");
        String pid = sc.nextLine();
        System.out.print("slot (yyyy-MM-dd HH:mm): ");
        String slot = sc.nextLine();
        String id = IdGenerator.nextId("A");
        Appointment a = new Appointment(id, did, pid, LocalDateTime.parse(slot, DateUtil.DEFAULT));
        appointmentService.create(a); // Observer will be notified
        System.out.println("✓ Appointment created: " + a);
    }

    private static void createBill(Scanner sc) {
        System.out.print("appointmentId: ");
        String aid = sc.nextLine();
        Appointment appt = appointmentService.findById(aid);
        if (appt == null) {
            System.out.println("Appointment not found!");
            return;
        }

        Doctor doctor = doctorService.findById(appt.getDoctorId());
        System.out.print("Bill type (STANDARD/INSURANCE/EMERGENCY): ");
        String typeStr = sc.nextLine().trim().toUpperCase();
        BillFactory.BillType billType = BillFactory.BillType.valueOf(typeStr);

        Bill bill = billingService.createBill(appt, doctor, billType);
        System.out.println("✓ Bill created: " + bill);

        // Demonstrate Strategy pattern
        System.out.print("Apply billing strategy? (STANDARD/INSURANCE/DISCOUNT): ");
        String strategyStr = sc.nextLine().trim().toUpperCase();
        if (!strategyStr.isEmpty()) {
            BillingStrategy strategy;
            switch (strategyStr) {
                case "INSURANCE":
                    strategy = new InsuranceBillingStrategy();
                    break;
                case "DISCOUNT":
                    System.out.print("Discount percentage: ");
                    double discount = Double.parseDouble(sc.nextLine());
                    strategy = new DiscountBillingStrategy(discount);
                    break;
                default:
                    strategy = new StandardBillingStrategy();
            }
            billingService.setBillingStrategy(strategy);
            double finalAmount = billingService.calculateFinalAmount(bill.getId());
            System.out.println("Strategy: " + billingService.getStrategyDescription());
            System.out.println("Final amount: $" + String.format("%.2f", finalAmount));
        }
    }

    private static void showAnalytics() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              ANALYTICS (Streams & Lambdas)             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        // Doctor analytics
        System.out.println("\n[Doctor Analytics]");
        System.out.printf("Average consultation fee: $%.2f%n", doctorService.getAverageFee());

        Map<Specialization, Long> doctorsBySpec = doctorService.getDoctorCountBySpecialization();
        System.out.println("Doctors by specialization:");
        doctorsBySpec.forEach((spec, count) -> System.out.printf("  %s: %d%n", spec, count));

        Doctor mostExpensive = doctorService.getMostExpensiveDoctor();
        if (mostExpensive != null) {
            System.out.println(
                    "Most expensive doctor: " + mostExpensive.getName() + " ($" + mostExpensive.getFee() + ")");
        }

        // Patient analytics
        System.out.println("\n[Patient Analytics]");
        System.out.printf("Average patient age: %.1f years%n", patientService.getAverageAge());
        System.out.printf("Patients aged 20-40: %d%n", patientService.countByAgeGroup(20, 40));

        // Appointment analytics
        System.out.println("\n[Appointment Analytics]");
        Map<String, Long> apptPerDoctor = appointmentService.getAppointmentsPerDoctor();
        System.out.println("Appointments per doctor:");
        apptPerDoctor.forEach((docId, count) -> {
            Doctor d = doctorService.findById(docId);
            System.out.printf("  %s: %d appointments%n", d != null ? d.getName() : docId, count);
        });

        Map<AppointmentStatus, Long> apptByStatus = appointmentService.getAppointmentsByStatus();
        System.out.println("Appointments by status:");
        apptByStatus.forEach((status, count) -> System.out.printf("  %s: %d%n", status, count));
    }

    private static void aiDoctorRecommendation(Scanner sc) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           AI Doctor Recommendation System              ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        System.out.print("Enter symptoms: ");
        String symptoms = sc.nextLine();

        List<Doctor> recommended = AIHelper.recommendDoctors(symptoms, doctorService.listAll());
        System.out.println("\nRecommended doctors:");
        if (recommended.isEmpty()) {
            System.out.println("No doctors found for these symptoms.");
        } else {
            for (int i = 0; i < recommended.size(); i++) {
                Doctor d = recommended.get(i);
                int availability = AIHelper.calculateAvailabilityScore(d.getId(),
                        appointmentService.listAll(), 7);
                System.out.printf("%d. %s (%s) - Fee: $%.2f - Availability: %d%%%n",
                        i + 1, d.getName(), d.getSpecialization(), d.getFee(), availability);
            }

            // Show best recommendation
            Doctor best = AIHelper.getBestRecommendation(symptoms, doctorService.listAll(),
                    appointmentService.listAll());
            if (best != null) {
                System.out.println("\n★ Best recommendation: " + best.getName());

                // Suggest slots
                List<LocalDateTime> slots = AIHelper.suggestSlots(best.getId(),
                        appointmentService.listAll(), LocalDateTime.now(), 3);
                System.out.println("Available slots (next 3 days):");
                for (int i = 0; i < Math.min(5, slots.size()); i++) {
                    System.out.println("  " + slots.get(i).format(DateUtil.DEFAULT));
                }
            }
        }
    }

    private static void saveDataToCSV() {
        try {
            CSVUtil.saveDoctors(doctorService.listAll(), Constants.DOCTORS_CSV);
            CSVUtil.savePatients(patientService.listAll(), Constants.PATIENTS_CSV);
            appointmentService.saveToCSV();
            System.out.println("✓ All data saved to CSV files successfully!");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void loadDataFromCSV() {
        try {
            List<Doctor> doctors = CSVUtil.loadDoctors(Constants.DOCTORS_CSV);
            for (Doctor d : doctors) {
                doctorService.addDoctor(d);
            }
            System.out.println("✓ Loaded " + doctors.size() + " doctors from CSV");

            List<Patient> patients = CSVUtil.loadPatients(Constants.PATIENTS_CSV);
            for (Patient p : patients) {
                patientService.addPatient(p);
            }
            System.out.println("✓ Loaded " + patients.size() + " patients from CSV");

            appointmentService.loadFromCSV();
        } catch (Exception e) {
            System.out.println("No existing data found, starting fresh.");
            seedSampleData();
        }
    }

    private static void demonstratePatterns() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║            Design Patterns Demonstration               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        // Singleton pattern
        System.out.println("\n[Singleton Pattern - IdGenerator]");
        System.out.println("IdGenerator instance: " + IdGenerator.getInstance());
        System.out.println("Next ID: " + IdGenerator.nextId("TEST"));

        // Factory pattern
        System.out.println("\n[Factory Pattern - Bill Creation]");
        Bill standardBill = BillFactory.createBill("B001", "A001", BillFactory.BillType.STANDARD);
        Bill insuranceBill = BillFactory.createBill("B002", "A002", BillFactory.BillType.INSURANCE);
        Bill emergencyBill = BillFactory.createBill("B003", "A003", BillFactory.BillType.EMERGENCY);
        standardBill.addItem("Consultation", 100);
        insuranceBill.addItem("Consultation", 100);
        emergencyBill.addItem("Consultation", 100);
        System.out.println("Standard: " + standardBill);
        System.out.println("Insurance: " + insuranceBill);
        System.out.println("Emergency: " + emergencyBill);

        // Strategy pattern
        System.out.println("\n[Strategy Pattern - Billing Strategies]");
        Bill testBill = BillFactory.createBill("B999", "A999", BillFactory.BillType.STANDARD);
        testBill.addItem("Test", 1000);

        BillingStrategy[] strategies = {
                new StandardBillingStrategy(),
                new InsuranceBillingStrategy(),
                new DiscountBillingStrategy(20)
        };

        for (BillingStrategy strategy : strategies) {
            billingService.setBillingStrategy(strategy);
            double amount = strategy.calculateTotal(testBill);
            System.out.printf("%s: $%.2f%n", strategy.getDescription(), amount);
        }

        // Observer pattern
        System.out.println("\n[Observer Pattern - Appointment Notifications]");
        System.out.println("Creating a test appointment (observer will be notified)...");
        Appointment testAppt = new Appointment(
                IdGenerator.nextId("A"),
                doctorService.listAll().get(0).getId(),
                patientService.listAll().get(0).getId(),
                LocalDateTime.now().plusDays(1));
        appointmentService.create(testAppt);

        // Cloning demonstration
        System.out.println("\n[Cloneable - Deep Copy]");
        Patient original = patientService.listAll().get(0);
        Patient cloned = original.clone();
        System.out.println("Original: " + original);
        System.out.println("Cloned: " + cloned);
        System.out.println("Are they the same object? " + (original == cloned));
        System.out.println("Are they equal? " + original.equals(cloned));
    }

    private static void listPatients() {
        System.out.println("\n[All Patients]");
        List<Patient> ps = patientService.listAll();
        ps.forEach(System.out::println);
    }

    private static void listDoctors() {
        System.out.println("\n[All Doctors]");
        List<Doctor> ds = doctorService.listAll();
        ds.forEach(System.out::println);
    }

    private static void listAppointments() {
        System.out.println("\n[All Appointments]");
        appointmentService.listAll().forEach(System.out::println);
    }

    private static void runDemo() {
        com.airtribe.meditrack.test.TestRunner.main(new String[] {});
    }

    private static void seedSampleData() {
        System.out.println("[INFO] Seeding sample data...");

        Doctor d1 = new Doctor(IdGenerator.nextId("D"), "Dr. Alice Smith", 45, Specialization.GENERAL, 300.0);
        Doctor d2 = new Doctor(IdGenerator.nextId("D"), "Dr. Bob Johnson", 50, Specialization.CARDIOLOGY, 500.0);
        Doctor d3 = new Doctor(IdGenerator.nextId("D"), "Dr. Carol White", 38, Specialization.DERMATOLOGY, 400.0);
        doctorService.addDoctor(d1);
        doctorService.addDoctor(d2);
        doctorService.addDoctor(d3);

        Patient p1 = new Patient(IdGenerator.nextId("P"), "John Doe", 30, "+123456789");
        p1.addMedicalHistory("Allergy: pollen");
        Patient p2 = new Patient(IdGenerator.nextId("P"), "Jane Smith", 25, "+987654321");
        p2.addMedicalHistory("Asthma");
        patientService.addPatient(p1);
        patientService.addPatient(p2);

        System.out.println("✓ Sample data seeded successfully!");
    }
}

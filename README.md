# MediTrack - Clinic & Appointment Management System

[![Java](https://img.shields.io/badge/Java-25-ora)](https://www.oracle.com/java/technologies/javase-jdk25-downloads.html)

## 📋 Project Overview

**MediTrack** is a comprehensive, modular, object-oriented Clinic & Appointment Management System implemented in Core Java. This project demonstrates advanced Java programming concepts, design patterns, and software engineering best practices through a real-world healthcare management application.

The system manages patients, doctors, appointments, and billing while showcasing:
- **Strong OOP Design** - Encapsulation, inheritance, polymorphism, and abstraction
- **SOLID Principles** - Clean, maintainable, and extensible architecture
- **Design Patterns** - Singleton, Factory, Strategy, Observer, and Template Method
- **Java 8+ Features** - Streams, lambdas, and functional programming
- **Advanced Concepts** - Cloning, immutability, generics, and concurrency basics

### 🎓 For Evaluators

**Please refer to [docs/Evaluation_Walkthrough.md](docs/Evaluation_Walkthrough.md)** for a comprehensive guide that maps each project requirement to its implementation in the codebase. This document includes:
- Direct links to relevant code sections
- Line-by-line references for each feature
- Complete coverage of all 105 points worth of requirements

## 🎯 Key Features

### Core Functionality
- ✅ **Patient Management** - Register, update, and search patients with medical history tracking
- ✅ **Doctor Management** - Manage doctors with specializations and consultation fees
- ✅ **Appointment Scheduling** - Book, view, and cancel appointments with status tracking
- ✅ **Billing System** - Generate bills with multiple billing strategies (Standard, Insurance, Discount)
- ✅ **Search & Analytics** - Dynamic search and comprehensive analytics using Java Streams

### Advanced Features
- 🤖 **AI-Powered Recommendations** - Rule-based doctor recommendation by symptoms
- 📊 **Analytics Dashboard** - Real-time statistics on doctors, patients, and appointments
- 💾 **Data Persistence** - CSV and Java Serialization support
- 🔔 **Notification System** - Observer pattern for appointment notifications
- 📝 **Command-line Support** - `--loadData` argument for data loading

## 🏗️ Architecture

### Package Structure
```
src/main/java/com/airtribe/meditrack/
├── Main.java                      # Application entry point with menu-driven UI
├── constants/                     # Application constants (tax rates, file paths)
├── entity/                        # Domain models
│   ├── Person.java               # Abstract base class
│   ├── Doctor.java               # Doctor entity
│   ├── Patient.java              # Patient entity (with cloning support)
│   ├── Appointment.java          # Appointment entity
│   ├── Bill.java                 # Bill entity
│   ├── BillSummary.java          # Immutable bill summary
│   ├── MedicalEntity.java        # Abstract template for medical entities
│   ├── Specialization.java       # Doctor specialization enum
│   └── AppointmentStatus.java    # Appointment status enum
├── service/                       # Business logic layer
│   ├── DoctorService.java        # Doctor operations
│   ├── PatientService.java       # Patient operations
│   ├── AppointmentService.java   # Appointment operations
│   └── BillingService.java       # Billing operations
├── util/                          # Utility classes
│   ├── Validator.java            # Centralized validation
│   ├── DateUtil.java             # Date/time utilities
│   ├── CSVUtil.java              # CSV file operations
│   ├── IdGenerator.java          # Singleton ID generator
│   ├── DataStore.java            # Generic data storage
│   ├── AIHelper.java             # AI recommendation engine
│   └── SerializationUtil.java    # Object serialization
├── contract/                      # Interfaces
│   ├── Searchable.java           # Generic search interface
│   └── Payable.java              # Payment interface
├── factory/                       # Factory pattern
│   └── BillFactory.java          # Bill creation factory
├── strategy/                      # Strategy pattern
│   ├── BillingStrategy.java      # Billing strategy interface
│   ├── StandardBillingStrategy.java
│   ├── InsuranceBillingStrategy.java
│   └── DiscountBillingStrategy.java
├── observer/                      # Observer pattern
│   ├── AppointmentObserver.java
│   └── ConsoleNotificationObserver.java
├── exception/                     # Custom exceptions
│   ├── AppointmentNotFoundException.java
│   └── InvalidDataException.java
└── test/
    └── TestRunner.java           # Manual test suite
```

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)** 17 or higher
- A terminal or command prompt
- (Optional) An IDE like IntelliJ IDEA, Eclipse, or VS Code

### Installation & Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd MeditrackAssignment
   ```

2. **Compile the project**
   ```bash
   javac -d out src/main/java/com/airtribe/meditrack/**/*.java
   ```

3. **Run the application**
   ```bash
   java -cp out com.airtribe.meditrack.Main
   ```

4. **Run with data loading** (if you have saved data)
   ```bash
   java -cp out com.airtribe.meditrack.Main --loadData
   ```

For detailed setup instructions with screenshots, see [docs/Setup_Instructions.md](docs/Setup_Instructions.md).

## 📖 Usage

The application provides a menu-driven console interface with the following options:

1. **Register Patient** - Add new patients to the system
2. **Register Doctor** - Add new doctors with specializations
3. **Schedule Appointment** - Book appointments between patients and doctors
4. **Generate Bill** - Create bills with different billing strategies
5. **View Analytics** - Display comprehensive statistics
6. **AI Doctor Recommendation** - Get doctor suggestions based on symptoms
7. **List All Doctors** - View all registered doctors
8. **List All Patients** - View all registered patients
9. **List All Appointments** - View all scheduled appointments
10. **Save Data** - Persist data to CSV files
11. **Run Tests** - Execute the test suite

### Example Workflow

```
1. Register a doctor (e.g., Dr. Smith, Cardiology)
2. Register a patient (e.g., John Doe)
3. Use AI recommendation to find suitable doctor for symptoms
4. Schedule an appointment
5. Generate a bill using preferred billing strategy
6. View analytics to see system statistics
```

## 🧪 Testing

Run the comprehensive test suite:
- From the menu: Select option `99`
- From code: The `TestRunner` class contains manual tests for all features

## 📚 Documentation

This project includes extensive documentation:

- **[Evaluation Walkthrough](docs/Evaluation_Walkthrough.md)** - Complete mapping of requirements to implementation ⭐
- **[Setup Instructions](docs/Setup_Instructions.md)** - Detailed installation guide
- **[JVM Report](docs/JVM_Report.md)** - Deep dive into JVM internals
- **[Design Decisions](docs/Design_Decisions.md)** - Architecture and design choices

## 🎓 Learning Objectives Demonstrated

This project demonstrates proficiency in:

- ✅ **Java Setup & JVM** - Understanding of JDK, JRE, and JVM internals
- ✅ **Core OOP** - Encapsulation, inheritance, polymorphism, abstraction
- ✅ **Advanced OOP** - Deep/shallow cloning, immutability, enums, static initialization
- ✅ **Collections & Generics** - ArrayList, HashMap, custom generic classes
- ✅ **Exception Handling** - Custom exceptions, chaining, try-with-resources
- ✅ **File I/O** - CSV parsing, serialization/deserialization
- ✅ **Concurrency Basics** - Thread-safe immutable classes, AtomicInteger
- ✅ **Design Patterns** - Singleton, Factory, Strategy, Observer, Template Method
- ✅ **Java 8+ Features** - Streams, lambdas, functional interfaces
- ✅ **Testing** - Manual test runner with comprehensive test coverage

## 🏆 Project Highlights

### Design Patterns Implemented
1. **Singleton** - `IdGenerator` for unique ID generation
2. **Factory** - `BillFactory` for creating different bill types
3. **Strategy** - Multiple billing strategies (Standard, Insurance, Discount)
4. **Observer** - Appointment notification system
5. **Template Method** - `MedicalEntity` abstract class

### Advanced Java Features
- **Generics** - `DataStore<T>` for type-safe storage
- **Streams & Lambdas** - Extensive use in analytics and search
- **Enums** - `Specialization` and `AppointmentStatus`
- **Immutability** - `BillSummary` as thread-safe immutable class
- **Cloning** - Deep copy implementation in `Patient` and `Appointment`

## 📊 Project Statistics

- **Total Classes**: 40+
- **Design Patterns**: 5
- **Lines of Code**: 2000+
- **Test Cases**: Comprehensive manual test suite
- **Documentation**: 4 detailed markdown files

## 🤝 Contributing

This is an educational project for Airtribe Java course. For questions or suggestions, please contact the author.

## 📝 License

This project is created for educational purposes as part of the Airtribe Java curriculum.

## 👨‍💻 Contributors

Kiriti Desarkar

Created as part of the Airtribe Java Assignment - MediTrack Project

---

**For detailed evaluation and code walkthrough, please see [docs/Evaluation_Walkthrough.md](docs/Evaluation_Walkthrough.md)**

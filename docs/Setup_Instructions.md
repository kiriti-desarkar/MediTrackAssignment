# MediTrack - Setup Instructions

## Prerequisites

### Java Development Kit (JDK)
- **Required Version**: JDK 8 or higher (JDK 11+ recommended)
- **Download**: https://www.oracle.com/java/technologies/downloads/

### Installation Steps

#### 1. Install JDK

**Windows:**
1. Download the JDK installer from Oracle website

<img src="./Setup_Screenshots/DownloadJDK.PNG" width="500"/>

2. Run the installer (.exe file)

<img src="./Setup_Screenshots/Installexe.PNG" width="400"/>

3. Follow the installation wizard

Just click "Next" on each screen until installation begins.

4. Note the installation path

<img src="./Setup_Screenshots/InstallationPath.PNG" width="400"/>

#### 2. Set Environment Variables

**Windows:**
1. Open System Properties → Advanced → Environment Variables

<img src="./Setup_Screenshots/EnvironmentVariables1.PNG" width="600"/>

2. Add/Edit `JAVA_HOME`:
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-25` (your JDK path)

<img src="./Setup_Screenshots/jdkpath.PNG" width="600"/>

3. Edit `Path` variable:
   - Add `%JAVA_HOME%\bin`

<img src="./Setup_Screenshots/environmentvariablepath.PNG" width="600"/>

#### 3. Verify Installation

Open Command Prompt and run:
```bash
java -version
javac -version
```

<img src="./Setup_Screenshots/javaversions.PNG" width="400"/>

## Project Setup

### 1. Clone/Download Project

```bash
git clone <repository-url>
cd MeditrackAssignment
```

### 2. Project Structure

```
MeditrackAssignment/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── airtribe/
│                   └── meditrack/
│                       ├── Main.java
│                       ├── entity/
│                       ├── service/
│                       ├── util/
│                       ├── factory/
│                       ├── strategy/
│                       ├── observer/
│                       ├── contract/         (instead of interface/ because interface is a reserved word)
│                       ├── constants/
│                       ├── exception/
│                       └── test/
├── docs/
│   ├── JVM_Report.md
│   └── Setup_Instructions.md
├── data/ (created automatically)
└── out/ (created after compilation)
```

## Compilation

### Option 1: Using Command Line

Navigate to project root directory:

```bash
# Create output directory
mkdir -p out

# Compile all Java files
javac -d out -sourcepath src/main/java src/main/java/com/airtribe/meditrack/**/*.java src/main/java/com/airtribe/meditrack/*.java
```

### Option 2: Using IDE (IntelliJ IDEA / Eclipse)

**IntelliJ IDEA:**
1. Open IntelliJ IDEA
2. File → Open → Select project folder
3. Wait for indexing to complete
4. Build → Build Project (Ctrl+F9)

## Running the Application

### Option 1: Command Line

```bash
# Navigate to output directory
cd out

# Run the main class
java com.airtribe.meditrack.Main
```

### Option 2: With Command-Line Arguments

```bash
# Load data from CSV files
java com.airtribe.meditrack.Main --loadData
```

### Option 3: Using IDE

**IntelliJ IDEA:**
1. Right-click on `Main.java`
2. Select "Run 'Main.main()'"

To add command-line arguments:
1. Run → Edit Configurations
2. Add `--loadData` in Program arguments
3. Click OK and run

## Features Overview

The MediTrack application provides:

1. **Patient Management** - Create, list, and search patients
2. **Doctor Management** - Create, list, and search doctors
3. **Appointment Scheduling** - Create and manage appointments
4. **Billing System** - Generate bills with different strategies
5. **AI Recommendations** - Get doctor recommendations based on symptoms
6. **Analytics** - View statistics using streams and lambdas
7. **Data Persistence** - Save/load data to/from CSV files
8. **Design Patterns** - Demonstrations of Singleton, Factory, Strategy, and Observer patterns

## Menu Options

```
1.  Create Patient
2.  Create Doctor
3.  List Patients
4.  List Doctors
5.  Create Appointment
6.  List Appointments
7.  Create Bill
8.  Show Analytics (Streams & Lambdas)
9.  AI Doctor Recommendation
10. Save Data to CSV
11. Demonstrate Design Patterns
99. Run Demo Tests
0.  Exit
```

## Testing

Run the test suite:

```bash
# From the menu, select option 99
# Or run directly:
java com.airtribe.meditrack.test.TestRunner
```

## Data Files

The application creates CSV files in the `data/` directory:
- `data/doctors.csv` - Doctor information
- `data/patients.csv` - Patient information
- `data/appointments.csv` - Appointment records

These files are created automatically when you save data (Menu option 10).

## Troubleshooting

### Common Issues

**Issue: "javac is not recognized"**
- Solution: Ensure JAVA_HOME is set correctly and %JAVA_HOME%\bin is in PATH

**Issue: "ClassNotFoundException"**
- Solution: Ensure you're running from the `out` directory or classpath is set correctly

**Issue: "Cannot find or load main class"**
- Solution: Use the fully qualified class name: `com.airtribe.meditrack.Main`

**Issue: CSV files not found**
- Solution: The `data/` directory is created automatically. Use `--loadData` only after saving data at least once.

## Additional Resources

- **JVM Report**: See `docs/JVM_Report.md` for JVM internals explanation
- **Implementation Walkthrough**: See `docs/Evaluation_Walkthrough.md` for feature mapping


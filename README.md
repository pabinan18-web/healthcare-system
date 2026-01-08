# NHS Healthcare Management System

## Project Overview
This is a Java Swing-based healthcare management system implementing the Model-View-Controller (MVC) architectural pattern and the Singleton design pattern for referral management.

## Architecture

### Three-Tier Architecture
1. **Presentation Tier (View)**: Java Swing GUI components
2. **Business Logic Tier (Controller)**: Controllers managing business operations
3. **Data Tier (Model)**: Entity classes and data management

### MVC Pattern Implementation
- **Model** (`src/model/`): Entity classes (Patient, Clinician, Appointment, Prescription, Referral, Facility, Staff)
- **View** (`src/view/`): Swing GUI panels and dialogs
- **Controller** (`src/controller/`): Business logic controllers

### Design Patterns
- **Singleton Pattern**: `ReferralManager` ensures single instance for referral processing, preventing resource conflicts and maintaining data consistency

## Features
- **Patient Management**: Add, edit, delete, and search patient records
- **Clinician Management**: View clinician information
- **Appointment Management**: Schedule and manage appointments
- **Prescription Management**: Create prescriptions with automatic output file generation
- **Referral Management**: Create referrals using Singleton pattern with automated email content generation

## File Structure
```
java-swing/
├── data/                   # CSV data files
│   ├── patients.csv
│   ├── clinicians.csv
│   ├── appointments.csv
│   ├── prescriptions.csv
│   ├── referrals.csv
│   ├── facilities.csv
│   └── staff.csv
├── output/                 # Generated output files
├── src/
│   ├── model/             # Entity classes
│   ├── view/              # GUI components
│   ├── controller/        # Business logic
│   └── util/              # CSV readers/writers
```

## Compilation and Execution

### Compile
```bash
javac -d bin -sourcepath src src/view/MainFrame.java
```

### Run
```bash
java -cp bin view.MainFrame
```

## Key Components

### Controllers
- `PatientController`: Manages patient CRUD operations
- `ClinicianController`: Manages clinician data
- `AppointmentController`: Handles appointment scheduling
- `PrescriptionController`: Manages prescriptions with file generation
- `ReferralController`: Integrates with ReferralManager Singleton

### Views
- `MainFrame`: Main application window with menu navigation
- `PatientPanel`: Patient management interface
- `PrescriptionPanel`: Prescription management with add functionality
- `ReferralPanel`: Referral management with Singleton integration

### Singleton Implementation
`ReferralManager` implements the Singleton pattern to:
- Maintain single instance across the application
- Manage referral queue consistently
- Generate email communications
- Prevent duplicate referral processing
- Maintain proper audit trails

## Output Files
- **Prescriptions**: `output/prescription_RXNNN.txt`
- **Referrals**: `output/referral_RNNN.txt`
- **Referral Communications**: `output/referral_communications.txt`

## Student Information
- **Name**: M I M SADIK
- **Email**: mm25adh@herts.ac.uk
- **Assignment**: Part 2 - Implementation
- **Module**: Software Architecture

## Technologies Used
- Java (JDK 8+)
- Java Swing for GUI
- CSV file handling for data persistence
- No external libraries or databases (as per requirements)

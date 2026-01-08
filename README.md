# NHS Healthcare Management System

## Overview
This is a Java Swing application for managing NHS healthcare records, including Patients, Clinicians, Appointments, Prescriptions, and Referrals.

## Architecture
- **MVC Pattern**: Strict separation of Model, View, and Controller.
- **Singleton Pattern**: Implemented in `ReferralManager` to strictly control referral logic.
- **Three-Tier Architecture**: Simulated via Presentation (Swing), Application (Controllers), and Data (CSV/File System).

## Usage
1. Compile the project:
   ```bash
   javac -d bin -sourcepath src src/view/MainFrame.java
   ```
2. Run the application:
   ```bash
   java -cp bin view.MainFrame
   ```

## Features
- **Role-Based Views**: Panels for Patients, Clinicians, Appointments, Prescriptions, referals.
- **Data Persistence**: All data is saved to `.csv` files in `data/`.
- **Output Generation**: Prescription and Referral letters are generated in `output/`.

## Author
Abinan Poobalasingam
Email: ap25aef@herts.ac.uk

package test;

import controller.*;
import model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TestDriver {
    public static void main(String[] args) {
        System.out.println("=== Starting NHS System Manual Test ===");
        
        try {
            // 1. Initialize Controllers (Simulates MainFrame initialization)
            System.out.println("\n[1] Initializing Controllers...");
            PatientController patientController = new PatientController();
            ClinicianController clinicianController = new ClinicianController();
            // AppointmentController appointmentController = new AppointmentController(); // Not needed for this basic test
            ReferralController referralController = new ReferralController(patientController, clinicianController);
            PrescriptionController prescriptionController = new PrescriptionController(patientController, clinicianController);
            
            // 2. Test Patient Loading & Creation
            System.out.println("\n[2] Testing Patient Operations...");
            List<Patient> initialPatients = patientController.getAllPatients();
            System.out.println("Initial Patient Count: " + initialPatients.size());
            
            String newPatientId = patientController.generateNextPatientId();
            Patient newPatient = new Patient(
                newPatientId, "TestFirstName", "TestLastName", 
                LocalDate.of(1990, 1, 1), "1234567890", "Male", 
                "07700900000", "test@example.com", "123 Test St", "TE1 1ST",
                "Emergency Contact", "07700900001", LocalDate.now(), "GP001"
            );
            
            boolean patientAdded = patientController.addPatient(newPatient);
            if (patientAdded) {
                System.out.println("SUCCESS: Added new patient " + newPatientId);
            } else {
                System.err.println("FAILURE: Could not add patient");
            }
            
            // 3. Test Referral Creation (Singleton & Output File)
            System.out.println("\n[3] Testing Referral Operations...");
            String newReferralId = referralController.generateNextReferralId();
            
            // Need a valid clinician ID
            List<Clinician> clinicians = clinicianController.getAllClinicians();
            if (clinicians.size() < 2) {
                 System.out.println("WARNING: Not enough clinicians to test referral properly (Need 2). Using dummy data if possible.");
            }
            
            String clinician1Id = clinicians.isEmpty() ? "C001" : clinicians.get(0).getClinicianId();
            String clinician2Id = clinicians.size() > 1 ? clinicians.get(1).getClinicianId() : "C002";
            
            Referral newReferral = new Referral(
                newReferralId, newPatientId, clinician1Id, clinician2Id,
                "F001", "F002", LocalDate.now(), "Urgent",
                "Test Reason", "Test Clinical Summary", "Test Investigations",
                "Pending", null, "Test Notes", LocalDate.now(), LocalDate.now()
            );
            
            boolean referralAdded = referralController.addReferral(newReferral);
             if (referralAdded) {
                System.out.println("SUCCESS: Added new referral " + newReferralId);
                // Verify output file creation checks would go here or be manual
            } else {
                System.err.println("FAILURE: Could not add referral");
            }

            // 4. Test Prescription Creation
             System.out.println("\n[4] Testing Prescription Operations...");
             String newPrescriptionId = prescriptionController.generateNextPrescriptionId();
             
             Prescription newPrescription = new Prescription(
                 newPrescriptionId, newPatientId, clinician1Id, null,
                 LocalDate.now(), "TestMeds", "500mg", "Twice daily",
                 7, "14 tablets", "Take with food", "Test Pharmacy",
                 "Issued", LocalDate.now(), null
             );
             
             boolean prescriptionAdded = prescriptionController.addPrescription(newPrescription);
             if (prescriptionAdded) {
                 System.out.println("SUCCESS: Added new prescription " + newPrescriptionId);
             } else {
                 System.err.println("FAILURE: Could not add prescription");
             }

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("FATAL: Test Driver crashed");
        }
        
        System.out.println("\n=== Test Complete ===");
    }
}

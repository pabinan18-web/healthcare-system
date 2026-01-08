package controller;

import model.*;
import util.CSVReader;
import util.CSVWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for Prescription management operations
 * Handles business logic for prescription CRUD operations and output file generation
 */
public class PrescriptionController {
    
    private List<Prescription> prescriptions;
    private PatientController patientController;
    private ClinicianController clinicianController;
    
    public PrescriptionController(PatientController patientController, ClinicianController clinicianController) {
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        loadPrescriptions();
    }
    
    /**
     * Load all prescriptions from CSV file
     */
    public void loadPrescriptions() {
        prescriptions = CSVReader.loadPrescriptions();
    }
    
    /**
     * Get all prescriptions
     */
    public List<Prescription> getAllPrescriptions() {
        return new ArrayList<>(prescriptions);
    }
    
    /**
     * Get prescription by ID
     */
    public Prescription getPrescriptionById(String prescriptionId) {
        return prescriptions.stream()
                .filter(p -> p.getPrescriptionId().equals(prescriptionId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Get prescriptions for a specific patient
     */
    public List<Prescription> getPrescriptionsByPatient(String patientId) {
        return prescriptions.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }
    
    /**
     * Add a new prescription and generate output file
     */
    public boolean addPrescription(Prescription prescription) {
        if (prescription == null || prescription.getPrescriptionId() == null) {
            return false;
        }
        
        if (getPrescriptionById(prescription.getPrescriptionId()) != null) {
            return false;
        }
        
        prescriptions.add(prescription);
        
        try {
            CSVWriter.appendPrescription(prescription);
            
            // Generate output file
            Patient patient = patientController.getPatientById(prescription.getPatientId());
            Clinician clinician = clinicianController.getClinicianById(prescription.getClinicianId());
            
            if (patient != null && clinician != null) {
                CSVWriter.savePrescriptionToOutputFile(prescription, patient, clinician);
            }
            
            return true;
        } catch (IOException e) {
            System.err.println("Error saving prescription: " + e.getMessage());
            prescriptions.remove(prescription);
            return false;
        }
    }
    
    /**
     * Update an existing prescription
     */
    public boolean updatePrescription(Prescription updatedPrescription) {
        if (updatedPrescription == null || updatedPrescription.getPrescriptionId() == null) {
            return false;
        }
        
        for (int i = 0; i < prescriptions.size(); i++) {
            if (prescriptions.get(i).getPrescriptionId().equals(updatedPrescription.getPrescriptionId())) {
                prescriptions.set(i, updatedPrescription);
                
                try {
                    CSVWriter.savePrescriptions(prescriptions);
                    return true;
                } catch (IOException e) {
                    System.err.println("Error updating prescription: " + e.getMessage());
                    return false;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Delete a prescription
     */
    public boolean deletePrescription(String prescriptionId) {
        Prescription prescription = getPrescriptionById(prescriptionId);
        if (prescription == null) {
            return false;
        }
        
        prescriptions.remove(prescription);
        
        try {
            CSVWriter.savePrescriptions(prescriptions);
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting prescription: " + e.getMessage());
            prescriptions.add(prescription);
            return false;
        }
    }
    
    /**
     * Generate next prescription ID
     */
    public String generateNextPrescriptionId() {
        int maxId = 0;
        for (Prescription p : prescriptions) {
            String id = p.getPrescriptionId().substring(2); // Remove 'RX' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("RX%03d", maxId + 1);
    }
}

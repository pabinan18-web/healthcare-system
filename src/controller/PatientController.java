package controller;

import model.*;
import util.CSVReader;
import util.CSVWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for Patient management operations
 * Handles business logic for patient CRUD operations
 */
public class PatientController {
    
    private List<Patient> patients;
    
    public PatientController() {
        loadPatients();
    }
    
    /**
     * Load all patients from CSV file
     */
    public void loadPatients() {
        patients = CSVReader.loadPatients();
    }
    
    /**
     * Get all patients
     */
    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }
    
    /**
     * Get patient by ID
     */
    public Patient getPatientById(String patientId) {
        return patients.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Add a new patient
     */
    public boolean addPatient(Patient patient) {
        if (patient == null || patient.getPatientId() == null) {
            return false;
        }
        
        // Check for duplicate ID
        if (getPatientById(patient.getPatientId()) != null) {
            return false;
        }
        
        patients.add(patient);
        
        try {
            CSVWriter.appendPatient(patient);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving patient: " + e.getMessage());
            patients.remove(patient);
            return false;
        }
    }
    
    /**
     * Update an existing patient
     */
    public boolean updatePatient(Patient updatedPatient) {
        if (updatedPatient == null || updatedPatient.getPatientId() == null) {
            return false;
        }
        
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getPatientId().equals(updatedPatient.getPatientId())) {
                patients.set(i, updatedPatient);
                
                try {
                    CSVWriter.savePatients(patients);
                    return true;
                } catch (IOException e) {
                    System.err.println("Error updating patient: " + e.getMessage());
                    return false;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Delete a patient
     */
    public boolean deletePatient(String patientId) {
        Patient patient = getPatientById(patientId);
        if (patient == null) {
            return false;
        }
        
        patients.remove(patient);
        
        try {
            CSVWriter.savePatients(patients);
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting patient: " + e.getMessage());
            patients.add(patient);
            return false;
        }
    }
    
    /**
     * Search patients by name
     */
    public List<Patient> searchPatientsByName(String searchTerm) {
        String search = searchTerm.toLowerCase();
        return patients.stream()
                .filter(p -> p.getFirstName().toLowerCase().contains(search) ||
                           p.getLastName().toLowerCase().contains(search))
                .collect(Collectors.toList());
    }
    
    /**
     * Generate next patient ID
     */
    public String generateNextPatientId() {
        int maxId = 0;
        for (Patient p : patients) {
            String id = p.getPatientId().substring(1); // Remove 'P' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("P%03d", maxId + 1);
    }
}

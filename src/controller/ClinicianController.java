package controller;

import model.*;
import util.CSVReader;
import util.CSVWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for Clinician management operations
 * Handles business logic for clinician CRUD operations
 */
public class ClinicianController {
    
    private List<Clinician> clinicians;
    
    public ClinicianController() {
        loadClinicians();
    }
    
    /**
     * Load all clinicians from CSV file
     */
    public void loadClinicians() {
        clinicians = CSVReader.loadClinicians();
    }
    
    /**
     * Get all clinicians
     */
    public List<Clinician> getAllClinicians() {
        return new ArrayList<>(clinicians);
    }
    
    /**
     * Get clinician by ID
     */
    public Clinician getClinicianById(String clinicianId) {
        return clinicians.stream()
                .filter(c -> c.getClinicianId().equals(clinicianId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Add a new clinician
     */
    public boolean addClinician(Clinician clinician) {
        if (clinician == null || clinician.getClinicianId() == null) {
            return false;
        }
        
        if (getClinicianById(clinician.getClinicianId()) != null) {
            return false;
        }
        
        clinicians.add(clinician);
        
        try {
            CSVWriter.saveClinicians(clinicians);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving clinician: " + e.getMessage());
            clinicians.remove(clinician);
            return false;
        }
    }
    
    /**
     * Update an existing clinician
     */
    public boolean updateClinician(Clinician updatedClinician) {
        if (updatedClinician == null || updatedClinician.getClinicianId() == null) {
            return false;
        }
        
        for (int i = 0; i < clinicians.size(); i++) {
            if (clinicians.get(i).getClinicianId().equals(updatedClinician.getClinicianId())) {
                clinicians.set(i, updatedClinician);
                
                try {
                    CSVWriter.saveClinicians(clinicians);
                    return true;
                } catch (IOException e) {
                    System.err.println("Error updating clinician: " + e.getMessage());
                    return false;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Delete a clinician
     */
    public boolean deleteClinician(String clinicianId) {
        Clinician clinician = getClinicianById(clinicianId);
        if (clinician == null) {
            return false;
        }
        
        clinicians.remove(clinician);
        
        try {
            CSVWriter.saveClinicians(clinicians);
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting clinician: " + e.getMessage());
            clinicians.add(clinician);
            return false;
        }
    }
    
    /**
     * Search clinicians by name or speciality
     */
    public List<Clinician> searchClinicians(String searchTerm) {
        String search = searchTerm.toLowerCase();
        return clinicians.stream()
                .filter(c -> c.getFirstName().toLowerCase().contains(search) ||
                           c.getLastName().toLowerCase().contains(search) ||
                           c.getSpeciality().toLowerCase().contains(search))
                .collect(Collectors.toList());
    }
}

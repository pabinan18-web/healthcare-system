package controller;

import model.*;
import util.CSVReader;
import util.CSVWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for Referral management operations
 * Integrates with ReferralManager Singleton pattern
 * Handles business logic for referral CRUD operations and output file generation
 */
public class ReferralController {
    
    private List<Referral> referrals;
    private ReferralManager referralManager;
    private PatientController patientController;
    private ClinicianController clinicianController;
    
    public ReferralController(PatientController patientController, ClinicianController clinicianController) {
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        this.referralManager = ReferralManager.getInstance();
        loadReferrals();
    }
    
    /**
     * Load all referrals from CSV file
     */
    public void loadReferrals() {
        referrals = CSVReader.loadReferrals();
        
        // Sync with ReferralManager Singleton
        for (Referral referral : referrals) {
            referralManager.addReferral(referral);
        }
        
        // Set counter for ID generation
        if (!referrals.isEmpty()) {
            int maxId = 0;
            for (Referral r : referrals) {
                String id = r.getReferralId().substring(1); // Remove 'R' prefix
                try {
                    int numId = Integer.parseInt(id);
                    if (numId > maxId) {
                        maxId = numId;
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid IDs
                }
            }
            referralManager.setReferralCounter(maxId + 1);
        }
    }
    
    /**
     * Get all referrals
     */
    public List<Referral> getAllReferrals() {
        return new ArrayList<>(referrals);
    }
    
    /**
     * Get referral by ID
     */
    public Referral getReferralById(String referralId) {
        return referralManager.getReferralById(referralId);
    }
    
    /**
     * Add a new referral using Singleton pattern and generate output file
     */
    public boolean addReferral(Referral referral) {
        if (referral == null || referral.getReferralId() == null) {
            return false;
        }
        
        if (getReferralById(referral.getReferralId()) != null) {
            return false;
        }
        
        // Add to Singleton manager
        referralManager.addReferral(referral);
        referrals.add(referral);
        
        try {
            CSVWriter.appendReferral(referral);
            
            // Generate output file
            Patient patient = patientController.getPatientById(referral.getPatientId());
            Clinician referringClinician = clinicianController.getClinicianById(referral.getReferringClinicianId());
            Clinician referredToClinician = clinicianController.getClinicianById(referral.getReferredToClinicianId());
            
            if (patient != null && referringClinician != null && referredToClinician != null) {
                CSVWriter.saveReferralToOutputFile(referral, patient, referringClinician, referredToClinician);
            }
            
            // Save email communications
            referralManager.saveReferralCommunications("output/referral_communications.txt");
            
            return true;
        } catch (IOException e) {
            System.err.println("Error saving referral: " + e.getMessage());
            referrals.remove(referral);
            referralManager.removeReferral(referral.getReferralId());
            return false;
        }
    }
    
    /**
     * Update an existing referral
     */
    public boolean updateReferral(Referral updatedReferral) {
        if (updatedReferral == null || updatedReferral.getReferralId() == null) {
            return false;
        }
        
        for (int i = 0; i < referrals.size(); i++) {
            if (referrals.get(i).getReferralId().equals(updatedReferral.getReferralId())) {
                referrals.set(i, updatedReferral);
                referralManager.updateReferralStatus(updatedReferral.getReferralId(), updatedReferral.getStatus());
                
                try {
                    CSVWriter.saveReferrals(referrals);
                    return true;
                } catch (IOException e) {
                    System.err.println("Error updating referral: " + e.getMessage());
                    return false;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Delete a referral
     */
    public boolean deleteReferral(String referralId) {
        Referral referral = getReferralById(referralId);
        if (referral == null) {
            return false;
        }
        
        referrals.remove(referral);
        referralManager.removeReferral(referralId);
        
        try {
            CSVWriter.saveReferrals(referrals);
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting referral: " + e.getMessage());
            referrals.add(referral);
            return false;
        }
    }
    
    /**
     * Generate next referral ID using Singleton
     */
    public String generateNextReferralId() {
        return referralManager.generateReferralId();
    }
    
    /**
     * Get ReferralManager instance
     */
    public ReferralManager getReferralManager() {
        return referralManager;
    }
}

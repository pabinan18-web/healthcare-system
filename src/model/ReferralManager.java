package model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * ReferralManager - Singleton pattern implementation
 * Manages referral queue, email communications, and electronic health record updates
 * Ensures single instance creation to prevent resource conflicts and maintain data consistency
 */
public class ReferralManager {
    
    // Singleton instance
    private static ReferralManager instance;
    
    // Referral queue and data
    private List<Referral> referralQueue;
    private List<String> emailLog;
    private int referralCounter;
    
    // Private constructor to prevent instantiation
    private ReferralManager() {
        this.referralQueue = new ArrayList<>();
        this.emailLog = new ArrayList<>();
        this.referralCounter = 1;
    }
    
    /**
     * Get the singleton instance of ReferralManager
     * Thread-safe implementation
     */
    public static synchronized ReferralManager getInstance() {
        if (instance == null) {
            instance = new ReferralManager();
        }
        return instance;
    }
    
    /**
     * Add a referral to the queue
     */
    public void addReferral(Referral referral) {
        referralQueue.add(referral);
        logEmailCommunication(referral);
    }
    
    /**
     * Get all referrals in the queue
     */
    public List<Referral> getAllReferrals() {
        return new ArrayList<>(referralQueue);
    }
    
    /**
     * Update referral status
     */
    public void updateReferralStatus(String referralId, String newStatus) {
        for (Referral referral : referralQueue) {
            if (referral.getReferralId().equals(referralId)) {
                referral.setStatus(newStatus);
                referral.setLastUpdated(java.time.LocalDate.now());
                logStatusUpdate(referralId, newStatus);
                break;
            }
        }
    }
    
    /**
     * Generate referral email content and persist to file
     */
    private void logEmailCommunication(Referral referral) {
        String emailContent = generateReferralEmail(referral);
        emailLog.add(emailContent);
    }
    
    /**
     * Generate referral email content
     */
    private String generateReferralEmail(Referral referral) {
        StringBuilder email = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        email.append("=========================================\n");
        email.append("NHS REFERRAL EMAIL\n");
        email.append("=========================================\n\n");
        email.append("Date: ").append(LocalDateTime.now().format(formatter)).append("\n");
        email.append("Referral ID: ").append(referral.getReferralId()).append("\n\n");
        email.append("PATIENT DETAILS:\n");
        email.append("Patient ID: ").append(referral.getPatientId()).append("\n\n");
        email.append("REFERRAL INFORMATION:\n");
        email.append("Referring Clinician: ").append(referral.getReferringClinicianId()).append("\n");
        email.append("Referred To: ").append(referral.getReferredToClinicianId()).append("\n");
        email.append("Urgency Level: ").append(referral.getUrgencyLevel()).append("\n");
        email.append("Referral Date: ").append(referral.getReferralDate()).append("\n\n");
        email.append("CLINICAL SUMMARY:\n");
        email.append(referral.getClinicalSummary()).append("\n\n");
        email.append("REASON FOR REFERRAL:\n");
        email.append(referral.getReferralReason()).append("\n\n");
        email.append("REQUESTED INVESTIGATIONS:\n");
        email.append(referral.getRequestedInvestigations()).append("\n\n");
        email.append("STATUS: ").append(referral.getStatus()).append("\n");
        email.append("=========================================\n\n");
        
        return email.toString();
    }
    
    /**
     * Log status update
     */
    private void logStatusUpdate(String referralId, String newStatus) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String logEntry = String.format("[%s] Referral %s status updated to: %s\n", 
            LocalDateTime.now().format(formatter), referralId, newStatus);
        emailLog.add(logEntry);
    }
    
    /**
     * Save all referral communications to file
     */
    public void saveReferralCommunications(String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            for (String log : emailLog) {
                writer.write(log);
                writer.write("\n");
            }
        }
    }
    
    /**
     * Generate next referral ID
     */
    public String generateReferralId() {
        String id = String.format("R%03d", referralCounter++);
        return id;
    }
    
    /**
     * Get referral by ID
     */
    public Referral getReferralById(String referralId) {
        for (Referral referral : referralQueue) {
            if (referral.getReferralId().equals(referralId)) {
                return referral;
            }
        }
        return null;
    }
    
    /**
     * Remove referral from queue
     */
    public boolean removeReferral(String referralId) {
        return referralQueue.removeIf(r -> r.getReferralId().equals(referralId));
    }
    
    /**
     * Set initial referral counter based on existing data
     */
    public void setReferralCounter(int counter) {
        this.referralCounter = counter;
    }
    
    /**
     * Clear referral queue (for testing purposes)
     */
    public void clearQueue() {
        referralQueue.clear();
    }
    
    /**
     * Get email log
     */
    public List<String> getEmailLog() {
        return new ArrayList<>(emailLog);
    }
}

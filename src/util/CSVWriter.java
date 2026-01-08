package util;

import model.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Utility class for writing data to CSV files
 * Handles persisting new records and updates to CSV files
 */
public class CSVWriter {
    
    private static final String DATA_PATH = "data/";
    private static final String OUTPUT_PATH = "output/";
    
    /**
     * Save patients to CSV file
     */
    public static void savePatients(List<Patient> patients) throws IOException {
        String filePath = DATA_PATH + "patients.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("patient_id,first_name,last_name,date_of_birth,nhs_number,gender,phone_number,email,address,postcode,emergency_contact_name,emergency_contact_phone,registration_date,gp_surgery_id");
            bw.newLine();
            
            // Write data
            for (Patient patient : patients) {
                bw.write(formatPatientCSV(patient));
                bw.newLine();
            }
        }
    }
    
    /**
     * Append a single patient to CSV file
     */
    public static void appendPatient(Patient patient) throws IOException {
        String filePath = DATA_PATH + "patients.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(formatPatientCSV(patient));
            bw.newLine();
        }
    }
    
    /**
     * Save clinicians to CSV file
     */
    public static void saveClinicians(List<Clinician> clinicians) throws IOException {
        String filePath = DATA_PATH + "clinicians.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("clinician_id,first_name,last_name,title,speciality,gmc_number,phone_number,email,workplace_id,workplace_type,employment_status,start_date");
            bw.newLine();
            
            // Write data
            for (Clinician clinician : clinicians) {
                bw.write(formatClinicianCSV(clinician));
                bw.newLine();
            }
        }
    }
    
    /**
     * Save appointments to CSV file
     */
    public static void saveAppointments(List<Appointment> appointments) throws IOException {
        String filePath = DATA_PATH + "appointments.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("appointment_id,patient_id,clinician_id,facility_id,appointment_date,appointment_time,duration_minutes,appointment_type,status,reason_for_visit,notes,created_date,last_modified");
            bw.newLine();
            
            // Write data
            for (Appointment appointment : appointments) {
                bw.write(formatAppointmentCSV(appointment));
                bw.newLine();
            }
        }
    }
    
    /**
     * Append a single appointment to CSV file
     */
    public static void appendAppointment(Appointment appointment) throws IOException {
        String filePath = DATA_PATH + "appointments.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(formatAppointmentCSV(appointment));
            bw.newLine();
        }
    }
    
    /**
     * Save prescriptions to CSV file
     */
    public static void savePrescriptions(List<Prescription> prescriptions) throws IOException {
        String filePath = DATA_PATH + "prescriptions.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("prescription_id,patient_id,clinician_id,appointment_id,prescription_date,medication_name,dosage,frequency,duration_days,quantity,instructions,pharmacy_name,status,issue_date,collection_date");
            bw.newLine();
            
            // Write data
            for (Prescription prescription : prescriptions) {
                bw.write(formatPrescriptionCSV(prescription));
                bw.newLine();
            }
        }
    }
    
    /**
     * Append a single prescription to CSV file
     */
    public static void appendPrescription(Prescription prescription) throws IOException {
        String filePath = DATA_PATH + "prescriptions.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(formatPrescriptionCSV(prescription));
            bw.newLine();
        }
    }
    
    /**
     * Save prescription to output text file with detailed content
     */
    public static void savePrescriptionToOutputFile(Prescription prescription, Patient patient, Clinician clinician) throws IOException {
        String fileName = OUTPUT_PATH + "prescription_" + prescription.getPrescriptionId() + ".txt";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write("========================================");
            bw.newLine();
            bw.write("        NHS PRESCRIPTION");
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
            bw.newLine();
            bw.write("Prescription ID: " + prescription.getPrescriptionId());
            bw.newLine();
            bw.write("Date Issued: " + prescription.getPrescriptionDate());
            bw.newLine();
            bw.newLine();
            bw.write("PATIENT INFORMATION:");
            bw.newLine();
            bw.write("Name: " + patient.getFullName());
            bw.newLine();
            bw.write("NHS Number: " + patient.getNhsNumber());
            bw.newLine();
            bw.write("Date of Birth: " + patient.getDateOfBirth());
            bw.newLine();
            bw.write("Address: " + patient.getAddress() + ", " + patient.getPostcode());
            bw.newLine();
            bw.newLine();
            bw.write("PRESCRIBER INFORMATION:");
            bw.newLine();
            bw.write("Name: " + clinician.getFullName());
            bw.newLine();
            bw.write("GMC Number: " + clinician.getGmcNumber());
            bw.newLine();
            bw.write("Contact: " + clinician.getPhoneNumber());
            bw.newLine();
            bw.newLine();
            bw.write("MEDICATION DETAILS:");
            bw.newLine();
            bw.write("Medication: " + prescription.getMedicationName());
            bw.newLine();
            bw.write("Dosage: " + prescription.getDosage());
            bw.newLine();
            bw.write("Frequency: " + prescription.getFrequency());
            bw.newLine();
            bw.write("Duration: " + prescription.getDurationDays() + " days");
            bw.newLine();
            bw.write("Quantity: " + prescription.getQuantity());
            bw.newLine();
            bw.newLine();
            bw.write("INSTRUCTIONS:");
            bw.newLine();
            bw.write(prescription.getInstructions());
            bw.newLine();
            bw.newLine();
            bw.write("PHARMACY:");
            bw.newLine();
            bw.write(prescription.getPharmacyName());
            bw.newLine();
            bw.newLine();
            bw.write("Status: " + prescription.getStatus());
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
        }
    }
    
    /**
     * Save referrals to CSV file
     */
    public static void saveReferrals(List<Referral> referrals) throws IOException {
        String filePath = DATA_PATH + "referrals.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("referral_id,patient_id,referring_clinician_id,referred_to_clinician_id,referring_facility_id,referred_to_facility_id,referral_date,urgency_level,referral_reason,clinical_summary,requested_investigations,status,appointment_id,notes,created_date,last_updated");
            bw.newLine();
            
            // Write data
            for (Referral referral : referrals) {
                bw.write(formatReferralCSV(referral));
                bw.newLine();
            }
        }
    }
    
    /**
     * Append a single referral to CSV file
     */
    public static void appendReferral(Referral referral) throws IOException {
        String filePath = DATA_PATH + "referrals.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(formatReferralCSV(referral));
            bw.newLine();
        }
    }
    
    /**
     * Save referral to output text file with email content
     */
    public static void saveReferralToOutputFile(Referral referral, Patient patient, 
                                                Clinician referringClinician, 
                                                Clinician referredToClinician) throws IOException {
        String fileName = OUTPUT_PATH + "referral_" + referral.getReferralId() + ".txt";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write("========================================");
            bw.newLine();
            bw.write("       NHS REFERRAL LETTER");
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
            bw.newLine();
            bw.write("Referral ID: " + referral.getReferralId());
            bw.newLine();
            bw.write("Date: " + referral.getReferralDate().format(formatter));
            bw.newLine();
            bw.write("Urgency: " + referral.getUrgencyLevel());
            bw.newLine();
            bw.newLine();
            bw.write("FROM:");
            bw.newLine();
            bw.write(referringClinician.getFullName());
            bw.newLine();
            bw.write(referringClinician.getSpeciality());
            bw.newLine();
            bw.write("Email: " + referringClinician.getEmail());
            bw.newLine();
            bw.write("Phone: " + referringClinician.getPhoneNumber());
            bw.newLine();
            bw.newLine();
            bw.write("TO:");
            bw.newLine();
            bw.write(referredToClinician.getFullName());
            bw.newLine();
            bw.write(referredToClinician.getSpeciality());
            bw.newLine();
            bw.newLine();
            bw.write("PATIENT DETAILS:");
            bw.newLine();
            bw.write("Name: " + patient.getFullName());
            bw.newLine();
            bw.write("NHS Number: " + patient.getNhsNumber());
            bw.newLine();
            bw.write("Date of Birth: " + patient.getDateOfBirth().format(formatter));
            bw.newLine();
            bw.write("Contact: " + patient.getPhoneNumber());
            bw.newLine();
            bw.write("Email: " + patient.getEmail());
            bw.newLine();
            bw.newLine();
            bw.write("REASON FOR REFERRAL:");
            bw.newLine();
            bw.write(referral.getReferralReason());
            bw.newLine();
            bw.newLine();
            bw.write("CLINICAL SUMMARY:");
            bw.newLine();
            bw.write(referral.getClinicalSummary());
            bw.newLine();
            bw.newLine();
            bw.write("REQUESTED INVESTIGATIONS:");
            bw.newLine();
            bw.write(referral.getRequestedInvestigations());
            bw.newLine();
            bw.newLine();
            bw.write("ADDITIONAL NOTES:");
            bw.newLine();
            bw.write(referral.getNotes() != null ? referral.getNotes() : "None");
            bw.newLine();
            bw.newLine();
            bw.write("Status: " + referral.getStatus());
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
        }
    }
    
    /**
     * Save facilities to CSV file
     */
    public static void saveFacilities(List<Facility> facilities) throws IOException {
        String filePath = DATA_PATH + "facilities.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("facility_id,facility_name,facility_type,address,postcode,phone_number,email,opening_hours,manager_name,capacity,specialities_offered");
            bw.newLine();
            
            // Write data
            for (Facility facility : facilities) {
                bw.write(formatFacilityCSV(facility));
                bw.newLine();
            }
        }
    }
    
    /**
     * Save staff to CSV file
     */
    public static void saveStaff(List<Staff> staffList) throws IOException {
        String filePath = DATA_PATH + "staff.csv";
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            bw.write("staff_id,first_name,last_name,role,department,facility_id,phone_number,email,employment_status,start_date,line_manager,access_level");
            bw.newLine();
            
            // Write data
            for (Staff staff : staffList) {
                bw.write(formatStaffCSV(staff));
                bw.newLine();
            }
        }
    }
    
    // Format methods for CSV output
    
    private static String formatPatientCSV(Patient p) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,\"%s\",%s,%s,%s,%s,%s",
            p.getPatientId(), p.getFirstName(), p.getLastName(),
            formatDate(p.getDateOfBirth()), p.getNhsNumber(), p.getGender(),
            p.getPhoneNumber(), p.getEmail(), p.getAddress(), p.getPostcode(),
            p.getEmergencyContactName(), p.getEmergencyContactPhone(),
            formatDate(p.getRegistrationDate()), p.getGpSurgeryId());
    }
    
    private static String formatClinicianCSV(Clinician c) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
            c.getClinicianId(), c.getFirstName(), c.getLastName(), c.getTitle(),
            c.getSpeciality(), c.getGmcNumber(), c.getPhoneNumber(), c.getEmail(),
            c.getWorkplaceId(), c.getWorkplaceType(), c.getEmploymentStatus(),
            formatDate(c.getStartDate()));
    }
    
    private static String formatAppointmentCSV(Appointment a) {
        return String.format("%s,%s,%s,%s,%s,%s,%d,%s,%s,%s,\"%s\",%s,%s",
            a.getAppointmentId(), a.getPatientId(), a.getClinicianId(),
            a.getFacilityId(), formatDate(a.getAppointmentDate()),
            formatTime(a.getAppointmentTime()), a.getDurationMinutes(),
            a.getAppointmentType(), a.getStatus(), a.getReasonForVisit(),
            a.getNotes(), formatDate(a.getCreatedDate()),
            formatDate(a.getLastModified()));
    }
    
    private static String formatPrescriptionCSV(Prescription p) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%d,%s,\"%s\",%s,%s,%s,%s",
            p.getPrescriptionId(), p.getPatientId(), p.getClinicianId(),
            p.getAppointmentId(), formatDate(p.getPrescriptionDate()),
            p.getMedicationName(), p.getDosage(), p.getFrequency(),
            p.getDurationDays(), p.getQuantity(), p.getInstructions(),
            p.getPharmacyName(), p.getStatus(), formatDate(p.getIssueDate()),
            formatDate(p.getCollectionDate()));
    }
    
    private static String formatReferralCSV(Referral r) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,\"%s\",\"%s\",%s,%s,\"%s\",%s,%s",
            r.getReferralId(), r.getPatientId(), r.getReferringClinicianId(),
            r.getReferredToClinicianId(), r.getReferringFacilityId(),
            r.getReferredToFacilityId(), formatDate(r.getReferralDate()),
            r.getUrgencyLevel(), r.getReferralReason(), r.getClinicalSummary(),
            r.getRequestedInvestigations(), r.getStatus(), r.getAppointmentId(),
            r.getNotes(), formatDate(r.getCreatedDate()),
            formatDate(r.getLastUpdated()));
    }
    
    private static String formatFacilityCSV(Facility f) {
        return String.format("%s,%s,%s,\"%s\",%s,%s,%s,\"%s\",%s,%d,%s",
            f.getFacilityId(), f.getFacilityName(), f.getFacilityType(),
            f.getAddress(), f.getPostcode(), f.getPhoneNumber(), f.getEmail(),
            f.getOpeningHours(), f.getManagerName(), f.getCapacity(),
            f.getSpecialitiesOffered());
    }
    
    private static String formatStaffCSV(Staff s) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
            s.getStaffId(), s.getFirstName(), s.getLastName(), s.getRole(),
            s.getDepartment(), s.getFacilityId(), s.getPhoneNumber(),
            s.getEmail(), s.getEmploymentStatus(), formatDate(s.getStartDate()),
            s.getLineManager(), s.getAccessLevel());
    }
    
    private static String formatDate(LocalDate date) {
        return date != null ? date.toString() : "";
    }
    
    private static String formatTime(LocalTime time) {
        return time != null ? time.toString() : "";
    }
}

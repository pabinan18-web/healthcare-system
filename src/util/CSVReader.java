package util;

import model.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading CSV files and loading data into model objects
 * Handles file I/O operations for all entity types
 */
public class CSVReader {
    
    private static final String DATA_PATH = "data/";
    
    /**
     * Load patients from CSV file
     */
    public static List<Patient> loadPatients() {
        List<Patient> patients = new ArrayList<>();
        String filePath = DATA_PATH + "patients.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 14) {
                    Patient patient = new Patient(
                        data[0], // patient_id
                        data[1], // first_name
                        data[2], // last_name
                        parseDate(data[3]), // date_of_birth
                        data[4], // nhs_number
                        data[5], // gender
                        data[6], // phone_number
                        data[7], // email
                        data[8], // address
                        data[9], // postcode
                        data[10], // emergency_contact_name
                        data[11], // emergency_contact_phone
                        parseDate(data[12]), // registration_date
                        data[13] // gp_surgery_id
                    );
                    patients.add(patient);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading patients: " + e.getMessage());
        }
        
        return patients;
    }
    
    /**
     * Load clinicians from CSV file
     */
    public static List<Clinician> loadClinicians() {
        List<Clinician> clinicians = new ArrayList<>();
        String filePath = DATA_PATH + "clinicians.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 12) {
                    Clinician clinician = new Clinician(
                        data[0], // clinician_id
                        data[1], // first_name
                        data[2], // last_name
                        data[3], // title
                        data[4], // speciality
                        data[5], // gmc_number
                        data[6], // phone_number
                        data[7], // email
                        data[8], // workplace_id
                        data[9], // workplace_type
                        data[10], // employment_status
                        parseDate(data[11]) // start_date
                    );
                    clinicians.add(clinician);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading clinicians: " + e.getMessage());
        }
        
        return clinicians;
    }
    
    /**
     * Load appointments from CSV file
     */
    public static List<Appointment> loadAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String filePath = DATA_PATH + "appointments.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 13) {
                    Appointment appointment = new Appointment(
                        data[0], // appointment_id
                        data[1], // patient_id
                        data[2], // clinician_id
                        data[3], // facility_id
                        parseDate(data[4]), // appointment_date
                        parseTime(data[5]), // appointment_time
                        parseInt(data[6]), // duration_minutes
                        data[7], // appointment_type
                        data[8], // status
                        data[9], // reason_for_visit
                        data[10], // notes
                        parseDate(data[11]), // created_date
                        parseDate(data[12]) // last_modified
                    );
                    appointments.add(appointment);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading appointments: " + e.getMessage());
        }
        
        return appointments;
    }
    
    /**
     * Load prescriptions from CSV file
     */
    public static List<Prescription> loadPrescriptions() {
        List<Prescription> prescriptions = new ArrayList<>();
        String filePath = DATA_PATH + "prescriptions.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 15) {
                    Prescription prescription = new Prescription(
                        data[0], // prescription_id
                        data[1], // patient_id
                        data[2], // clinician_id
                        data[3], // appointment_id
                        parseDate(data[4]), // prescription_date
                        data[5], // medication_name
                        data[6], // dosage
                        data[7], // frequency
                        parseInt(data[8]), // duration_days
                        data[9], // quantity
                        data[10], // instructions
                        data[11], // pharmacy_name
                        data[12], // status
                        parseDate(data[13]), // issue_date
                        parseDate(data[14]) // collection_date
                    );
                    prescriptions.add(prescription);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading prescriptions: " + e.getMessage());
        }
        
        return prescriptions;
    }
    
    /**
     * Load referrals from CSV file
     */
    public static List<Referral> loadReferrals() {
        List<Referral> referrals = new ArrayList<>();
        String filePath = DATA_PATH + "referrals.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 16) {
                    Referral referral = new Referral(
                        data[0], // referral_id
                        data[1], // patient_id
                        data[2], // referring_clinician_id
                        data[3], // referred_to_clinician_id
                        data[4], // referring_facility_id
                        data[5], // referred_to_facility_id
                        parseDate(data[6]), // referral_date
                        data[7], // urgency_level
                        data[8], // referral_reason
                        data[9], // clinical_summary
                        data[10], // requested_investigations
                        data[11], // status
                        data[12], // appointment_id
                        data[13], // notes
                        parseDate(data[14]), // created_date
                        parseDate(data[15]) // last_updated
                    );
                    referrals.add(referral);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading referrals: " + e.getMessage());
        }
        
        return referrals;
    }
    
    /**
     * Load facilities from CSV file
     */
    public static List<Facility> loadFacilities() {
        List<Facility> facilities = new ArrayList<>();
        String filePath = DATA_PATH + "facilities.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 11) {
                    Facility facility = new Facility(
                        data[0], // facility_id
                        data[1], // facility_name
                        data[2], // facility_type
                        data[3], // address
                        data[4], // postcode
                        data[5], // phone_number
                        data[6], // email
                        data[7], // opening_hours
                        data[8], // manager_name
                        parseInt(data[9]), // capacity
                        data[10] // specialities_offered
                    );
                    facilities.add(facility);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading facilities: " + e.getMessage());
        }
        
        return facilities;
    }
    
    /**
     * Load staff from CSV file
     */
    public static List<Staff> loadStaff() {
        List<Staff> staffList = new ArrayList<>();
        String filePath = DATA_PATH + "staff.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] data = parseCSVLine(line);
                if (data.length >= 12) {
                    Staff staff = new Staff(
                        data[0], // staff_id
                        data[1], // first_name
                        data[2], // last_name
                        data[3], // role
                        data[4], // department
                        data[5], // facility_id
                        data[6], // phone_number
                        data[7], // email
                        data[8], // employment_status
                        parseDate(data[9]), // start_date
                        data[10], // line_manager
                        data[11] // access_level
                    );
                    staffList.add(staff);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading staff: " + e.getMessage());
        }
        
        return staffList;
    }
    
    /**
     * Parse CSV line handling quoted fields
     */
    private static String[] parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder field = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(field.toString().trim());
                field = new StringBuilder();
            } else {
                field.append(c);
            }
        }
        result.add(field.toString().trim());
        
        return result.toArray(new String[0]);
    }
    
    /**
     * Parse date string to LocalDate
     */
    private static LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr.trim());
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * Parse time string to LocalTime
     */
    private static LocalTime parseTime(String timeStr) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalTime.parse(timeStr.trim());
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * Parse integer string
     */
    private static int parseInt(String intStr) {
        if (intStr == null || intStr.trim().isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(intStr.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}

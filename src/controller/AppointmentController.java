package controller;

import model.*;
import util.CSVReader;
import util.CSVWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for Appointment management operations
 * Handles business logic for appointment CRUD operations
 */
public class AppointmentController {
    
    private List<Appointment> appointments;
    
    public AppointmentController() {
        loadAppointments();
    }
    
    /**
     * Load all appointments from CSV file
     */
    public void loadAppointments() {
        appointments = CSVReader.loadAppointments();
    }
    
    /**
     * Get all appointments
     */
    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }
    
    /**
     * Get appointment by ID
     */
    public Appointment getAppointmentById(String appointmentId) {
        return appointments.stream()
                .filter(a -> a.getAppointmentId().equals(appointmentId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Get appointments for a specific patient
     */
    public List<Appointment> getAppointmentsByPatient(String patientId) {
        return appointments.stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }
    
    /**
     * Get appointments for a specific clinician
     */
    public List<Appointment> getAppointmentsByClinician(String clinicianId) {
        return appointments.stream()
                .filter(a -> a.getClinicianId().equals(clinicianId))
                .collect(Collectors.toList());
    }
    
    /**
     * Add a new appointment
     */
    public boolean addAppointment(Appointment appointment) {
        if (appointment == null || appointment.getAppointmentId() == null) {
            return false;
        }
        
        if (getAppointmentById(appointment.getAppointmentId()) != null) {
            return false;
        }
        
        appointments.add(appointment);
        
        try {
            CSVWriter.appendAppointment(appointment);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving appointment: " + e.getMessage());
            appointments.remove(appointment);
            return false;
        }
    }
    
    /**
     * Update an existing appointment
     */
    public boolean updateAppointment(Appointment updatedAppointment) {
        if (updatedAppointment == null || updatedAppointment.getAppointmentId() == null) {
            return false;
        }
        
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getAppointmentId().equals(updatedAppointment.getAppointmentId())) {
                appointments.set(i, updatedAppointment);
                
                try {
                    CSVWriter.saveAppointments(appointments);
                    return true;
                } catch (IOException e) {
                    System.err.println("Error updating appointment: " + e.getMessage());
                    return false;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Delete an appointment
     */
    public boolean deleteAppointment(String appointmentId) {
        Appointment appointment = getAppointmentById(appointmentId);
        if (appointment == null) {
            return false;
        }
        
        appointments.remove(appointment);
        
        try {
            CSVWriter.saveAppointments(appointments);
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting appointment: " + e.getMessage());
            appointments.add(appointment);
            return false;
        }
    }
    
    /**
     * Generate next appointment ID
     */
    public String generateNextAppointmentId() {
        int maxId = 0;
        for (Appointment a : appointments) {
            String id = a.getAppointmentId().substring(1); // Remove 'A' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("A%03d", maxId + 1);
    }
}

package view;

import controller.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Dialog for adding/editing appointment information
 */
public class AppointmentDialog extends JDialog {
    
    private Appointment appointment;
    private JTextField idField, dateField, timeField, durationField, reasonField, notesField;
    private JComboBox<String> patientCombo, clinicianCombo, facilityCombo, typeCombo, statusCombo;
    private PatientController patientController;
    private ClinicianController clinicianController;
    private boolean confirmed = false;
    
    public AppointmentDialog(Frame owner, String appointmentId,
                            PatientController patientController,
                            ClinicianController clinicianController) {
        super(owner, "Add Appointment", true);
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        
        setSize(550, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridLayout(12, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Initialize fields
        idField = new JTextField(appointmentId);
        idField.setEditable(false);
        
        // Patient combo box
        patientCombo = new JComboBox<>();
        for (Patient p : patientController.getAllPatients()) {
            patientCombo.addItem(p.getPatientId() + " - " + p.getFullName());
        }
        
        // Clinician combo box
        clinicianCombo = new JComboBox<>();
        for (Clinician c : clinicianController.getAllClinicians()) {
            clinicianCombo.addItem(c.getClinicianId() + " - " + c.getFullName());
        }
        
        // Facility combo box
        facilityCombo = new JComboBox<>(new String[]{"S001", "S002", "S003", "H001", "H002", "H003"});
        
        dateField = new JTextField(LocalDate.now().toString());
        timeField = new JTextField("09:00");
        durationField = new JTextField("15");
        
        typeCombo = new JComboBox<>(new String[]{
            "Routine Consultation", 
            "Follow-up", 
            "Urgent Consultation", 
            "Specialist Consultation",
            "Vaccination",
            "Health Check",
            "Emergency"
        });
        
        statusCombo = new JComboBox<>(new String[]{"Scheduled", "Completed", "Cancelled", "No-Show"});
        reasonField = new JTextField();
        notesField = new JTextField();
        
        // Add components
        formPanel.add(new JLabel("Appointment ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Patient:"));
        formPanel.add(patientCombo);
        formPanel.add(new JLabel("Clinician:"));
        formPanel.add(clinicianCombo);
        formPanel.add(new JLabel("Facility ID:"));
        formPanel.add(facilityCombo);
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("Time (HH:MM):"));
        formPanel.add(timeField);
        formPanel.add(new JLabel("Duration (minutes):"));
        formPanel.add(durationField);
        formPanel.add(new JLabel("Appointment Type:"));
        formPanel.add(typeCombo);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusCombo);
        formPanel.add(new JLabel("Reason for Visit:"));
        formPanel.add(reasonField);
        formPanel.add(new JLabel("Notes:"));
        formPanel.add(notesField);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> saveAppointment());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(new JScrollPane(formPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void saveAppointment() {
        try {
            String patientId = ((String) patientCombo.getSelectedItem()).split(" - ")[0];
            String clinicianId = ((String) clinicianCombo.getSelectedItem()).split(" - ")[0];
            String facilityId = (String) facilityCombo.getSelectedItem();
            
            LocalDate date = LocalDate.parse(dateField.getText().trim());
            LocalTime time = LocalTime.parse(timeField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());
            LocalDate today = LocalDate.now();
            
            appointment = new Appointment(
                idField.getText().trim(),
                patientId,
                clinicianId,
                facilityId,
                date,
                time,
                duration,
                (String) typeCombo.getSelectedItem(),
                (String) statusCombo.getSelectedItem(),
                reasonField.getText().trim(),
                notesField.getText().trim(),
                today,
                today
            );
            
            confirmed = true;
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + ex.getMessage() + "\nPlease check date (YYYY-MM-DD) and time (HH:MM) format.", 
                "Invalid Input", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public Appointment getAppointment() {
        return confirmed ? appointment : null;
    }
}

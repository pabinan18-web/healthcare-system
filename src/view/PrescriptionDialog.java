package view;

import controller.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * Dialog for adding/editing prescription information
 */
public class PrescriptionDialog extends JDialog {
    
    private Prescription prescription;
    private JTextField idField, medicationField, dosageField, frequencyField;
    private JTextField durationField, quantityField, instructionsField, pharmacyField;
    private JComboBox<String> patientCombo, clinicianCombo, statusCombo;
    private PatientController patientController;
    private ClinicianController clinicianController;
    private boolean confirmed = false;
    
    public PrescriptionDialog(Frame owner, String prescriptionId, 
                             PatientController patientController,
                             ClinicianController clinicianController) {
        super(owner, "Add Prescription", true);
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        
        setSize(500, 550);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridLayout(12, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Initialize fields
        idField = new JTextField(prescriptionId);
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
        
        medicationField = new JTextField();
        dosageField = new JTextField();
        frequencyField = new JTextField();
        durationField = new JTextField();
        quantityField = new JTextField();
        instructionsField = new JTextField();
        pharmacyField = new JTextField();
        statusCombo = new JComboBox<>(new String[]{"Issued", "Collected", "Pending"});
        
        // Add components
        formPanel.add(new JLabel("Prescription ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Patient:"));
        formPanel.add(patientCombo);
        formPanel.add(new JLabel("Clinician:"));
        formPanel.add(clinicianCombo);
        formPanel.add(new JLabel("Medication Name:"));
        formPanel.add(medicationField);
        formPanel.add(new JLabel("Dosage (e.g., 500mg):"));
        formPanel.add(dosageField);
        formPanel.add(new JLabel("Frequency:"));
        formPanel.add(frequencyField);
        formPanel.add(new JLabel("Duration (days):"));
        formPanel.add(durationField);
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);
        formPanel.add(new JLabel("Instructions:"));
        formPanel.add(instructionsField);
        formPanel.add(new JLabel("Pharmacy Name:"));
        formPanel.add(pharmacyField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusCombo);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> savePrescription());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(new JScrollPane(formPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void savePrescription() {
        try {
            String patientId = ((String) patientCombo.getSelectedItem()).split(" - ")[0];
            String clinicianId = ((String) clinicianCombo.getSelectedItem()).split(" - ")[0];
            int duration = Integer.parseInt(durationField.getText().trim());
            LocalDate today = LocalDate.now();
            
            prescription = new Prescription(
                idField.getText().trim(),
                patientId,
                clinicianId,
                "", // appointment_id - empty
                today,
                medicationField.getText().trim(),
                dosageField.getText().trim(),
                frequencyField.getText().trim(),
                duration,
                quantityField.getText().trim(),
                instructionsField.getText().trim(),
                pharmacyField.getText().trim(),
                (String) statusCombo.getSelectedItem(),
                today,
                null // collection_date
            );
            
            confirmed = true;
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + ex.getMessage() + "\nPlease check all fields.", 
                "Invalid Input", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public Prescription getPrescription() {
        return confirmed ? prescription : null;
    }
}

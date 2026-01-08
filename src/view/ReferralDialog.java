package view;

import controller.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * Dialog for adding/editing referral information
 */
public class ReferralDialog extends JDialog {
    
    private Referral referral;
    private JTextField idField, reasonField, investigationsField, notesField;
    private JTextArea clinicalSummaryArea;
    private JComboBox<String> patientCombo, referringClinicianCombo, referredToClinicianCombo;
    private JComboBox<String> urgencyCombo, statusCombo;
    private PatientController patientController;
    private ClinicianController clinicianController;
    private boolean confirmed = false;
    
    public ReferralDialog(Frame owner, String referralId,
                         PatientController patientController,
                         ClinicianController clinicianController) {
        super(owner, "Add Referral", true);
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        
        setSize(600, 600);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Initialize fields
        idField = new JTextField(referralId);
        idField.setEditable(false);
        
        // Patient combo box
        patientCombo = new JComboBox<>();
        for (Patient p : patientController.getAllPatients()) {
            patientCombo.addItem(p.getPatientId() + " - " + p.getFullName());
        }
        
        // Referring clinician combo box
        referringClinicianCombo = new JComboBox<>();
        for (Clinician c : clinicianController.getAllClinicians()) {
            referringClinicianCombo.addItem(c.getClinicianId() + " - " + c.getFullName());
        }
        
        // Referred to clinician combo box
        referredToClinicianCombo = new JComboBox<>();
        for (Clinician c : clinicianController.getAllClinicians()) {
            referredToClinicianCombo.addItem(c.getClinicianId() + " - " + c.getFullName());
        }
        
        urgencyCombo = new JComboBox<>(new String[]{"Routine", "Urgent", "Emergency", "Non-urgent"});
        statusCombo = new JComboBox<>(new String[]{"New", "Pending", "In Progress", "Completed"});
        reasonField = new JTextField();
        clinicalSummaryArea = new JTextArea(4, 30);
        clinicalSummaryArea.setLineWrap(true);
        clinicalSummaryArea.setWrapStyleWord(true);
        investigationsField = new JTextField();
        notesField = new JTextField();
        
        // Add components
        int row = 0;
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Referral ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(idField, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Patient:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(patientCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Referring Clinician:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(referringClinicianCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Referred To Clinician:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(referredToClinicianCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Urgency Level:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(urgencyCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Referral Reason:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(reasonField, gbc);
        
        gbc.gridx = 0; gbc.gridy = row; gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(new JLabel("Clinical Summary:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++; gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(new JScrollPane(clinicalSummaryArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Requested Investigations:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(investigationsField, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(statusCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Notes:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(notesField, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save & Generate Referral File");
        saveBtn.addActionListener(e -> saveReferral());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(new JScrollPane(formPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void saveReferral() {
        try {
            String patientId = ((String) patientCombo.getSelectedItem()).split(" - ")[0];
            String referringClinicianId = ((String) referringClinicianCombo.getSelectedItem()).split(" - ")[0];
            String referredToClinicianId = ((String) referredToClinicianCombo.getSelectedItem()).split(" - ")[0];
            LocalDate today = LocalDate.now();
            
            // Get facility IDs from clinicians
            Clinician refClinician = clinicianController.getClinicianById(referringClinicianId);
            Clinician toClinician = clinicianController.getClinicianById(referredToClinicianId);
            
            referral = new Referral(
                idField.getText().trim(),
                patientId,
                referringClinicianId,
                referredToClinicianId,
                refClinician.getWorkplaceId(),
                toClinician.getWorkplaceId(),
                today,
                (String) urgencyCombo.getSelectedItem(),
                reasonField.getText().trim(),
                clinicalSummaryArea.getText().trim(),
                investigationsField.getText().trim(),
                (String) statusCombo.getSelectedItem(),
                "", // appointment_id
                notesField.getText().trim(),
                today,
                today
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
    
    public Referral getReferral() {
        return confirmed ? referral : null;
    }
}

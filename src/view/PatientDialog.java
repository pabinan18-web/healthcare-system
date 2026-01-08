package view;

import model.Patient;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Dialog for adding/editing patient information
 */
public class PatientDialog extends JDialog {
    
    private Patient patient;
    private JTextField idField, firstNameField, lastNameField, dobField;
    private JTextField nhsField, phoneField, emailField, addressField, postcodeField;
    private JTextField emergencyNameField, emergencyPhoneField, gpSurgeryField;
    private JComboBox<String> genderCombo;
    private boolean confirmed = false;
    
    public PatientDialog(Frame owner, String title, String patientId) {
        super(owner, title, true);
        setSize(600, 550);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridLayout(14, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Initialize fields
        idField = new JTextField();
        idField.setEditable(false);
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        dobField = new JTextField();
        nhsField = new JTextField();
        genderCombo = new JComboBox<>(new String[]{"M", "F", "Other"});
        phoneField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();
        postcodeField = new JTextField();
        emergencyNameField = new JTextField();
        emergencyPhoneField = new JTextField();
        gpSurgeryField = new JTextField();
        
        // Add components
        formPanel.add(new JLabel("Patient ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Date of Birth (YYYY-MM-DD):"));
        formPanel.add(dobField);
        formPanel.add(new JLabel("NHS Number:"));
        formPanel.add(nhsField);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderCombo);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("Postcode:"));
        formPanel.add(postcodeField);
        formPanel.add(new JLabel("Emergency Contact Name:"));
        formPanel.add(emergencyNameField);
        formPanel.add(new JLabel("Emergency Contact Phone:"));
        formPanel.add(emergencyPhoneField);
        formPanel.add(new JLabel("GP Surgery ID:"));
        formPanel.add(gpSurgeryField);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> savePatient());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        idField.setText(patientId);
    }
    
    public PatientDialog(Frame owner, String title, Patient existingPatient) {
        super(owner, title, true);
        setSize(600, 550);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridLayout(14, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Initialize fields
        idField = new JTextField();
        idField.setEditable(false);
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        dobField = new JTextField();
        nhsField = new JTextField();
        genderCombo = new JComboBox<>(new String[]{"M", "F", "Other"});
        phoneField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();
        postcodeField = new JTextField();
        emergencyNameField = new JTextField();
        emergencyPhoneField = new JTextField();
        gpSurgeryField = new JTextField();
        
        // Add components
        formPanel.add(new JLabel("Patient ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Date of Birth (YYYY-MM-DD):"));
        formPanel.add(dobField);
        formPanel.add(new JLabel("NHS Number:"));
        formPanel.add(nhsField);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderCombo);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("Postcode:"));
        formPanel.add(postcodeField);
        formPanel.add(new JLabel("Emergency Contact Name:"));
        formPanel.add(emergencyNameField);
        formPanel.add(new JLabel("Emergency Contact Phone:"));
        formPanel.add(emergencyPhoneField);
        formPanel.add(new JLabel("GP Surgery ID:"));
        formPanel.add(gpSurgeryField);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> savePatient());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Populate fields if editing
        if (existingPatient != null) {
            populateFields(existingPatient);
        }
    }
    
    private void populateFields(Patient p) {
        idField.setText(p.getPatientId());
        firstNameField.setText(p.getFirstName());
        lastNameField.setText(p.getLastName());
        dobField.setText(p.getDateOfBirth() != null ? p.getDateOfBirth().toString() : "");
        nhsField.setText(p.getNhsNumber());
        genderCombo.setSelectedItem(p.getGender());
        phoneField.setText(p.getPhoneNumber());
        emailField.setText(p.getEmail());
        addressField.setText(p.getAddress());
        postcodeField.setText(p.getPostcode());
        emergencyNameField.setText(p.getEmergencyContactName());
        emergencyPhoneField.setText(p.getEmergencyContactPhone());
        gpSurgeryField.setText(p.getGpSurgeryId());
    }
    
    private void savePatient() {
        try {
            LocalDate dob = LocalDate.parse(dobField.getText().trim());
            LocalDate regDate = LocalDate.now();
            
            patient = new Patient(
                idField.getText().trim(),
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                dob,
                nhsField.getText().trim(),
                (String) genderCombo.getSelectedItem(),
                phoneField.getText().trim(),
                emailField.getText().trim(),
                addressField.getText().trim(),
                postcodeField.getText().trim(),
                emergencyNameField.getText().trim(),
                emergencyPhoneField.getText().trim(),
                regDate,
                gpSurgeryField.getText().trim()
            );
            
            confirmed = true;
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + ex.getMessage(), 
                "Invalid Input", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public Patient getPatient() {
        return confirmed ? patient : null;
    }
}

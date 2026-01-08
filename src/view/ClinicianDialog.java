package view;

import model.Clinician;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * Dialog for adding/editing clinician information
 */
public class ClinicianDialog extends JDialog {
    
    private Clinician clinician;
    private JTextField idField, firstNameField, lastNameField, titleField;
    private JTextField specialityField, gmcField, phoneField, emailField;
    private JTextField workplaceIdField, workplaceTypeField, statusField;
    private boolean confirmed = false;
    
    public ClinicianDialog(Frame owner, String title, Clinician existingClinician) {
        super(owner, title, true);
        setSize(500, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        
        JPanel formPanel = new JPanel(new GridLayout(12, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        idField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        titleField = new JTextField();
        specialityField = new JTextField();
        gmcField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        workplaceIdField = new JTextField();
        workplaceTypeField = new JTextField();
        statusField = new JTextField();
        
        formPanel.add(new JLabel("Clinician ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Title (e.g., Dr.):"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Speciality:"));
        formPanel.add(specialityField);
        formPanel.add(new JLabel("GMC Number:"));
        formPanel.add(gmcField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Workplace ID:"));
        formPanel.add(workplaceIdField);
        formPanel.add(new JLabel("Workplace Type:"));
        formPanel.add(workplaceTypeField);
        formPanel.add(new JLabel("Employment Status:"));
        formPanel.add(statusField);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> saveClinician());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(new JScrollPane(formPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        if (existingClinician != null) {
            populateFields(existingClinician);
        } else {
            idField.setText(generateNextId());
        }
    }
    
    private void populateFields(Clinician c) {
        idField.setText(c.getClinicianId());
        titleField.setText(c.getTitle());
        firstNameField.setText(c.getFirstName());
        lastNameField.setText(c.getLastName());
        specialityField.setText(c.getSpeciality());
        gmcField.setText(c.getGmcNumber());
        phoneField.setText(c.getPhoneNumber());
        emailField.setText(c.getEmail());
        workplaceIdField.setText(c.getWorkplaceId());
        workplaceTypeField.setText(c.getWorkplaceType());
        statusField.setText(c.getEmploymentStatus());
    }
    
    private void saveClinician() {
        try {
            clinician = new Clinician(
                idField.getText().trim(),
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                titleField.getText().trim(),
                specialityField.getText().trim(),
                gmcField.getText().trim(),
                phoneField.getText().trim(),
                emailField.getText().trim(),
                workplaceIdField.getText().trim(),
                workplaceTypeField.getText().trim(),
                statusField.getText().trim(),
                LocalDate.now()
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
    
    private String generateNextId() {
        return "C" + String.format("%03d", (int)(Math.random() * 1000));
    }
    
    public Clinician getClinician() {
        return confirmed ? clinician : null;
    }
}

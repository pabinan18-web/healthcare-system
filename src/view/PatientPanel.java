package view;

import controller.PatientController;
import model.Patient;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Patient management panel - View layer
 * Displays, adds, edits, and deletes patient records
 */
public class PatientPanel extends JPanel {
    
    private PatientController controller;
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    public PatientPanel(PatientController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Title
        JLabel titleLabel = new JLabel("Patient Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Create table
        createTable();
        
        // Create button panel
        createButtonPanel();
        
        // Load data
        refreshTable();
    }
    
    /**
     * Create patient table
     */
    private void createTable() {
        String[] columnNames = {"ID", "First Name", "Last Name", "DOB", "NHS Number", 
                                "Gender", "Phone", "Email", "Address", "Postcode"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        patientTable = new JTable(tableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.setRowHeight(25);
        patientTable.getTableHeader().setReorderingAllowed(false);
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Create button panel
     */
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new BorderLayout(10, 10));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> searchPatients());
        searchPanel.add(searchBtn);
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());
        searchPanel.add(refreshBtn);
        
        // Action buttons panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addBtn = new JButton("Add Patient");
        addBtn.addActionListener(e -> addPatient());
        JButton editBtn = new JButton("Edit Patient");
        editBtn.addActionListener(e -> editPatient());
        JButton deleteBtn = new JButton("Delete Patient");
        deleteBtn.addActionListener(e -> deletePatient());
        
        actionPanel.add(addBtn);
        actionPanel.add(editBtn);
        actionPanel.add(deleteBtn);
        
        buttonPanel.add(searchPanel, BorderLayout.WEST);
        buttonPanel.add(actionPanel, BorderLayout.EAST);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Refresh table with all patients
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Patient> patients = controller.getAllPatients();
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getPatientId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getDateOfBirth(),
                patient.getNhsNumber(),
                patient.getGender(),
                patient.getPhoneNumber(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getPostcode()
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Search patients
     */
    private void searchPatients() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            refreshTable();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Patient> patients = controller.searchPatientsByName(searchTerm);
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getPatientId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getDateOfBirth(),
                patient.getNhsNumber(),
                patient.getGender(),
                patient.getPhoneNumber(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getPostcode()
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Add new patient
     */
    private void addPatient() {
        PatientDialog dialog = new PatientDialog((Frame) SwingUtilities.getWindowAncestor(this), 
                                                 "Add Patient", controller.generateNextPatientId());
        dialog.setVisible(true);
        
        Patient patient = dialog.getPatient();
        if (patient != null) {
            if (controller.addPatient(patient)) {
                JOptionPane.showMessageDialog(this, "Patient added successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error adding patient!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Edit selected patient
     */
    private void editPatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a patient to edit!");
            return;
        }
        
        String patientId = (String) tableModel.getValueAt(selectedRow, 0);
        Patient patient = controller.getPatientById(patientId);
        
        PatientDialog dialog = new PatientDialog((Frame) SwingUtilities.getWindowAncestor(this), 
                                                 "Edit Patient", patient);
        dialog.setVisible(true);
        
        Patient updatedPatient = dialog.getPatient();
        if (updatedPatient != null) {
            if (controller.updatePatient(updatedPatient)) {
                JOptionPane.showMessageDialog(this, "Patient updated successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error updating patient!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Delete selected patient
     */
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a patient to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this patient?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String patientId = (String) tableModel.getValueAt(selectedRow, 0);
            if (controller.deletePatient(patientId)) {
                JOptionPane.showMessageDialog(this, "Patient deleted successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting patient!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

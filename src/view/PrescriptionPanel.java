package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Prescription management panel - View layer
 */
public class PrescriptionPanel extends JPanel {
    
    private PrescriptionController controller;
    private PatientController patientController;
    private ClinicianController clinicianController;
    private JTable prescriptionTable;
    private DefaultTableModel tableModel;
    
    public PrescriptionPanel(PrescriptionController controller, PatientController patientController,
                            ClinicianController clinicianController) {
        this.controller = controller;
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Prescription Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        createTable();
        createButtonPanel();
        refreshTable();
    }
    
    private void createTable() {
        String[] columnNames = {"ID", "Patient ID", "Medication", "Dosage", "Frequency", 
                                "Duration", "Status", "Pharmacy", "Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        prescriptionTable = new JTable(tableModel);
        prescriptionTable.setRowHeight(25);
        add(new JScrollPane(prescriptionTable), BorderLayout.CENTER);
    }
    
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addBtn = new JButton("Add Prescription");
        addBtn.addActionListener(e -> addPrescription());
        buttonPanel.add(addBtn);
        
        JButton editBtn = new JButton("Edit Status");
        editBtn.addActionListener(e -> editPrescription());
        buttonPanel.add(editBtn);
        
        JButton deleteBtn = new JButton("Delete Prescription");
        deleteBtn.addActionListener(e -> deletePrescription());
        buttonPanel.add(deleteBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Add new prescription
     */
    private void addPrescription() {
        String prescriptionId = controller.generateNextPrescriptionId();
        PrescriptionDialog dialog = new PrescriptionDialog(
            (Frame) SwingUtilities.getWindowAncestor(this),
            prescriptionId,
            patientController,
            clinicianController
        );
        dialog.setVisible(true);
        
        Prescription prescription = dialog.getPrescription();
        if (prescription != null) {
            if (controller.addPrescription(prescription)) {
                JOptionPane.showMessageDialog(this, 
                    "Prescription added successfully!\nOutput file generated in output/ directory",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error adding prescription!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Prescription> prescriptions = controller.getAllPrescriptions();
        
        for (Prescription rx : prescriptions) {
            Object[] row = {
                rx.getPrescriptionId(),
                rx.getPatientId(),
                rx.getMedicationName(),
                rx.getDosage(),
                rx.getFrequency(),
                rx.getDurationDays() + " days",
                rx.getStatus(),
                rx.getPharmacyName(),
                rx.getPrescriptionDate()
            };
            tableModel.addRow(row);
        }
    }
    
    private void editPrescription() {
        int selectedRow = prescriptionTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a prescription to edit!");
            return;
        }
        
        String prescriptionId = (String) tableModel.getValueAt(selectedRow, 0);
        Prescription prescription = controller.getPrescriptionById(prescriptionId);
        
        String[] options = {"Issued", "Collected", "Pending"};
        String newStatus = (String) JOptionPane.showInputDialog(this, 
            "Update prescription status:", 
            "Edit Prescription", 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            options, 
            prescription.getStatus());
        
        if (newStatus != null) {
            prescription.setStatus(newStatus);
            if (newStatus.equals("Collected") && prescription.getCollectionDate() == null) {
                prescription.setCollectionDate(java.time.LocalDate.now());
            }
            if (controller.updatePrescription(prescription)) {
                JOptionPane.showMessageDialog(this, "Prescription status updated successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error updating prescription!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deletePrescription() {
        int selectedRow = prescriptionTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a prescription to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this prescription?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String prescriptionId = (String) tableModel.getValueAt(selectedRow, 0);
            if (controller.deletePrescription(prescriptionId)) {
                JOptionPane.showMessageDialog(this, "Prescription deleted successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting prescription!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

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
}

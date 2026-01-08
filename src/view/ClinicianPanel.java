package view;

import controller.ClinicianController;
import model.Clinician;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Clinician management panel - View layer
 * Displays clinicians and provides basic view functionality
 */
public class ClinicianPanel extends JPanel {
    
    private ClinicianController controller;
    private JTable clinicianTable;
    private DefaultTableModel tableModel;
    
    public ClinicianPanel(ClinicianController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Title
        JLabel titleLabel = new JLabel("Clinician Management");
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
    
    private void createTable() {
        String[] columnNames = {"ID", "Title", "First Name", "Last Name", "Speciality", 
                                "GMC Number", "Phone", "Email", "Workplace", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        clinicianTable = new JTable(tableModel);
        clinicianTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        clinicianTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(clinicianTable);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addBtn = new JButton("Add Clinician");
        addBtn.addActionListener(e -> addClinician());
        buttonPanel.add(addBtn);
        
        JButton editBtn = new JButton("Edit Clinician");
        editBtn.addActionListener(e -> editClinician());
        buttonPanel.add(editBtn);
        
        JButton deleteBtn = new JButton("Delete Clinician");
        deleteBtn.addActionListener(e -> deleteClinician());
        buttonPanel.add(deleteBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void addClinician() {
        ClinicianDialog dialog = new ClinicianDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add Clinician", null);
        dialog.setVisible(true);
        
        Clinician clinician = dialog.getClinician();
        if (clinician != null) {
            if (controller.addClinician(clinician)) {
                JOptionPane.showMessageDialog(this, "Clinician added successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error adding clinician!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void editClinician() {
        int selectedRow = clinicianTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a clinician to edit!");
            return;
        }
        
        String clinicianId = (String) tableModel.getValueAt(selectedRow, 0);
        Clinician clinician = controller.getClinicianById(clinicianId);
        
        ClinicianDialog dialog = new ClinicianDialog((Frame) SwingUtilities.getWindowAncestor(this), "Edit Clinician", clinician);
        dialog.setVisible(true);
        
        Clinician updatedClinician = dialog.getClinician();
        if (updatedClinician != null) {
            if (controller.updateClinician(updatedClinician)) {
                JOptionPane.showMessageDialog(this, "Clinician updated successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error updating clinician!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deleteClinician() {
        int selectedRow = clinicianTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a clinician to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this clinician?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String clinicianId = (String) tableModel.getValueAt(selectedRow, 0);
            if (controller.deleteClinician(clinicianId)) {
                JOptionPane.showMessageDialog(this, "Clinician deleted successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting clinician!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Clinician> clinicians = controller.getAllClinicians();
        
        for (Clinician clinician : clinicians) {
            Object[] row = {
                clinician.getClinicianId(),
                clinician.getTitle(),
                clinician.getFirstName(),
                clinician.getLastName(),
                clinician.getSpeciality(),
                clinician.getGmcNumber(),
                clinician.getPhoneNumber(),
                clinician.getEmail(),
                clinician.getWorkplaceId(),
                clinician.getEmploymentStatus()
            };
            tableModel.addRow(row);
        }
    }
}

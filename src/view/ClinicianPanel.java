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
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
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

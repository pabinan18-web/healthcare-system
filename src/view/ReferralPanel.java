package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Referral management panel - View layer
 * Integrates with ReferralManager Singleton
 */
public class ReferralPanel extends JPanel {
    
    private ReferralController controller;
    private PatientController patientController;
    private ClinicianController clinicianController;
    private JTable referralTable;
    private DefaultTableModel tableModel;
    
    public ReferralPanel(ReferralController controller, PatientController patientController,
                        ClinicianController clinicianController) {
        this.controller = controller;
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Referral Management (Singleton Pattern)");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        createTable();
        createButtonPanel();
        refreshTable();
    }
    
    private void createTable() {
        String[] columnNames = {"ID", "Patient ID", "From Clinician", "To Clinician", 
                                "Urgency", "Reason", "Status", "Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        referralTable = new JTable(tableModel);
        referralTable.setRowHeight(25);
        add(new JScrollPane(referralTable), BorderLayout.CENTER);
    }
    
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addBtn = new JButton("Add Referral");
        addBtn.addActionListener(e -> addReferral());
        buttonPanel.add(addBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Add new referral using Singleton pattern
     */
    private void addReferral() {
        String referralId = controller.generateNextReferralId();
        ReferralDialog dialog = new ReferralDialog(
            (Frame) SwingUtilities.getWindowAncestor(this),
            referralId,
            patientController,
            clinicianController
        );
        dialog.setVisible(true);
        
        Referral referral = dialog.getReferral();
        if (referral != null) {
            if (controller.addReferral(referral)) {
                JOptionPane.showMessageDialog(this, 
                    "Referral added successfully!\n" +
                    "Output file generated in output/ directory\n" +
                    "Processed through ReferralManager Singleton",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error adding referral!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Referral> referrals = controller.getAllReferrals();
        
        for (Referral ref : referrals) {
            Object[] row = {
                ref.getReferralId(),
                ref.getPatientId(),
                ref.getReferringClinicianId(),
                ref.getReferredToClinicianId(),
                ref.getUrgencyLevel(),
                ref.getReferralReason(),
                ref.getStatus(),
                ref.getReferralDate()
            };
            tableModel.addRow(row);
        }
    }
}

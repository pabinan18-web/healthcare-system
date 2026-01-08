package view;

import controller.*;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Appointment management panel - View layer
 */
public class AppointmentPanel extends JPanel {
    
    private AppointmentController controller;
    private PatientController patientController;
    private ClinicianController clinicianController;
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    
    public AppointmentPanel(AppointmentController controller, PatientController patientController, 
                           ClinicianController clinicianController) {
        this.controller = controller;
        this.patientController = patientController;
        this.clinicianController = clinicianController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Appointment Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        createTable();
        createButtonPanel();
        refreshTable();
    }
    
    private void createTable() {
        String[] columnNames = {"ID", "Patient ID", "Clinician ID", "Date", "Time", 
                                "Type", "Status", "Reason", "Duration"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        appointmentTable = new JTable(tableModel);
        appointmentTable.setRowHeight(25);
        add(new JScrollPane(appointmentTable), BorderLayout.CENTER);
    }
    
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addBtn = new JButton("Add Appointment");
        addBtn.addActionListener(e -> addAppointment());
        buttonPanel.add(addBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Add new appointment
     */
    private void addAppointment() {
        String appointmentId = controller.generateNextAppointmentId();
        AppointmentDialog dialog = new AppointmentDialog(
            (Frame) SwingUtilities.getWindowAncestor(this),
            appointmentId,
            patientController,
            clinicianController
        );
        dialog.setVisible(true);
        
        Appointment appointment = dialog.getAppointment();
        if (appointment != null) {
            if (controller.addAppointment(appointment)) {
                JOptionPane.showMessageDialog(this, 
                    "Appointment scheduled successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error adding appointment!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Appointment> appointments = controller.getAllAppointments();
        
        for (Appointment apt : appointments) {
            Object[] row = {
                apt.getAppointmentId(),
                apt.getPatientId(),
                apt.getClinicianId(),
                apt.getAppointmentDate(),
                apt.getAppointmentTime(),
                apt.getAppointmentType(),
                apt.getStatus(),
                apt.getReasonForVisit(),
                apt.getDurationMinutes() + " min"
            };
            tableModel.addRow(row);
        }
    }
}

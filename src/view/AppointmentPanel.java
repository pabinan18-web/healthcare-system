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
        
        JButton editBtn = new JButton("Edit Appointment");
        editBtn.addActionListener(e -> editAppointment());
        buttonPanel.add(editBtn);
        
        JButton deleteBtn = new JButton("Delete Appointment");
        deleteBtn.addActionListener(e -> deleteAppointment());
        buttonPanel.add(deleteBtn);
        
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
    
    private void editAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to edit!");
            return;
        }
        
        String appointmentId = (String) tableModel.getValueAt(selectedRow, 0);
        Appointment appointment = controller.getAppointmentById(appointmentId);
        
        // For simplicity, just allow status update
        String[] options = {"Scheduled", "Completed", "Cancelled", "No-Show"};
        String newStatus = (String) JOptionPane.showInputDialog(this, 
            "Update appointment status:", 
            "Edit Appointment", 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            options, 
            appointment.getStatus());
        
        if (newStatus != null) {
            appointment.setStatus(newStatus);
            appointment.setLastModified(java.time.LocalDate.now());
            if (controller.updateAppointment(appointment)) {
                JOptionPane.showMessageDialog(this, "Appointment updated successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error updating appointment!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deleteAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this appointment?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String appointmentId = (String) tableModel.getValueAt(selectedRow, 0);
            if (controller.deleteAppointment(appointmentId)) {
                JOptionPane.showMessageDialog(this, "Appointment deleted successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting appointment!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

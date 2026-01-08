package view;

import controller.*;
import javax.swing.*;
import java.awt.*;

/**
 * Main application frame implementing MVC View layer
 * Provides menu system and navigation for healthcare management system
 */
public class MainFrame extends JFrame {
    
    // Controllers
    private PatientController patientController;
    private ClinicianController clinicianController;
    private AppointmentController appointmentController;
    private PrescriptionController prescriptionController;
    private ReferralController referralController;
    
    // Main panel
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    public MainFrame() {
        // Initialize controllers
        initializeControllers();
        
        // Setup frame
        setTitle("NHS Healthcare Management System");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create menu bar
        createMenuBar();
        
        // Create main panel with CardLayout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Add home panel
        mainPanel.add(createHomePanel(), "HOME");
        
        // Add content panels
        mainPanel.add(new PatientPanel(patientController), "PATIENTS");
        mainPanel.add(new ClinicianPanel(clinicianController), "CLINICIANS");
        mainPanel.add(new AppointmentPanel(appointmentController, patientController, clinicianController), "APPOINTMENTS");
        mainPanel.add(new PrescriptionPanel(prescriptionController, patientController, clinicianController), "PRESCRIPTIONS");
        mainPanel.add(new ReferralPanel(referralController, patientController, clinicianController), "REFERRALS");
        
        add(mainPanel);
        
        // Show home panel
        cardLayout.show(mainPanel, "HOME");
    }
    
    /**
     * Initialize all controllers
     */
    private void initializeControllers() {
        patientController = new PatientController();
        clinicianController = new ClinicianController();
        appointmentController = new AppointmentController();
        prescriptionController = new PrescriptionController(patientController, clinicianController);
        referralController = new ReferralController(patientController, clinicianController);
    }
    
    /**
     * Create menu bar with navigation options
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem homeItem = new JMenuItem("Home");
        homeItem.addActionListener(e -> cardLayout.show(mainPanel, "HOME"));
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(homeItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Patients menu
        JMenu patientsMenu = new JMenu("Patients");
        JMenuItem viewPatientsItem = new JMenuItem("View Patients");
        viewPatientsItem.addActionListener(e -> cardLayout.show(mainPanel, "PATIENTS"));
        patientsMenu.add(viewPatientsItem);
        
        // Clinicians menu
        JMenu cliniciansMenu = new JMenu("Clinicians");
        JMenuItem viewCliniciansItem = new JMenuItem("View Clinicians");
        viewCliniciansItem.addActionListener(e -> cardLayout.show(mainPanel, "CLINICIANS"));
        cliniciansMenu.add(viewCliniciansItem);
        
        // Appointments menu
        JMenu appointmentsMenu = new JMenu("Appointments");
        JMenuItem viewAppointmentsItem = new JMenuItem("View Appointments");
        viewAppointmentsItem.addActionListener(e -> cardLayout.show(mainPanel, "APPOINTMENTS"));
        appointmentsMenu.add(viewAppointmentsItem);
        
        // Prescriptions menu
        JMenu prescriptionsMenu = new JMenu("Prescriptions");
        JMenuItem viewPrescriptionsItem = new JMenuItem("View Prescriptions");
        viewPrescriptionsItem.addActionListener(e -> cardLayout.show(mainPanel, "PRESCRIPTIONS"));
        prescriptionsMenu.add(viewPrescriptionsItem);
        
        // Referrals menu
        JMenu referralsMenu = new JMenu("Referrals");
        JMenuItem viewReferralsItem = new JMenuItem("View Referrals");
        viewReferralsItem.addActionListener(e -> cardLayout.show(mainPanel, "REFERRALS"));
        referralsMenu.add(viewReferralsItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        
        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(patientsMenu);
        menuBar.add(cliniciansMenu);
        menuBar.add(appointmentsMenu);
        menuBar.add(prescriptionsMenu);
        menuBar.add(referralsMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    /**
     * Create home panel
     */
    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(new Color(245, 250, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(41, 128, 185));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        JLabel titleLabel = new JLabel("NHS Healthcare Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        // Center panel with buttons
        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 25, 25));
        centerPanel.setBackground(new Color(245, 250, 255));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(60, 120, 60, 120));
        
        // Create navigation buttons
        JButton patientsBtn = createHomeButton("Patients", "Manage patient records");
        patientsBtn.addActionListener(e -> cardLayout.show(mainPanel, "PATIENTS"));
        
        JButton cliniciansBtn = createHomeButton("Clinicians", "Manage clinician information");
        cliniciansBtn.addActionListener(e -> cardLayout.show(mainPanel, "CLINICIANS"));
        
        JButton appointmentsBtn = createHomeButton("Appointments", "Schedule and view appointments");
        appointmentsBtn.addActionListener(e -> cardLayout.show(mainPanel, "APPOINTMENTS"));
        
        JButton prescriptionsBtn = createHomeButton("Prescriptions", "Manage prescriptions");
        prescriptionsBtn.addActionListener(e -> cardLayout.show(mainPanel, "PRESCRIPTIONS"));
        
        JButton referralsBtn = createHomeButton("Referrals", "Manage patient referrals");
        referralsBtn.addActionListener(e -> cardLayout.show(mainPanel, "REFERRALS"));
        
        JButton exitBtn = createHomeButton("Exit", "Close application");
        exitBtn.addActionListener(e -> System.exit(0));
        
        centerPanel.add(patientsBtn);
        centerPanel.add(cliniciansBtn);
        centerPanel.add(appointmentsBtn);
        centerPanel.add(prescriptionsBtn);
        centerPanel.add(referralsBtn);
        centerPanel.add(exitBtn);
        
        // Footer panel
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 250, 255));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        JLabel footerLabel = new JLabel("MVC Architecture | Singleton Pattern for Referrals | Three-Tier Design");
        footerLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        footerLabel.setForeground(new Color(100, 100, 100));
        footerPanel.add(footerLabel);
        
        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(footerPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Create styled home button
     */
    private JButton createHomeButton(String title, String description) {
        String buttonText = "<html><div style='text-align:center;'>" +
                "<div style='font-size:18px; font-weight:bold; color:#1F3A60;'>" + title + "</div>" +
                "<div style='margin-top:8px; font-size:12px; color:#2C4C7E;'>" + description + "</div>" +
                "</div></html>";
        JButton button = new JButton(buttonText);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setBackground(new Color(228, 240, 255));
        button.setForeground(new Color(33, 45, 68));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(true);
        button.setOpaque(true);

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(208, 228, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(228, 240, 255));
            }
        });

        return button;
    }
    
    /**
     * Show about dialog
     */
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "NHS Healthcare Management System\n\n" +
            "Version 1.0\n" +
            "Developed using Java Swing\n\n" +
            "Architecture:\n" +
            "- Model-View-Controller Pattern\n" +
            "- Singleton Pattern for Referral Management\n" +
            "- Three-Tier Architecture\n\n" +
            "Student: M I M SADIK\n" +
            "Email: mm25adh@herts.ac.uk",
            "About",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Main method to launch application
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}

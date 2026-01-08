package model;

import java.time.LocalDate;

/**
 * Clinician model class representing doctors, nurses, and medical specialists
 */
public class Clinician extends User {
    private String clinicianId;
    private String title;
    private String speciality;
    private String gmcNumber;
    private String workplaceId;
    private String workplaceType;
    private String employmentStatus;
    private LocalDate startDate;

    // Constructor
    public Clinician(String clinicianId, String firstName, String lastName, String title,
            String speciality, String gmcNumber, String phoneNumber, String email,
            String workplaceId, String workplaceType, String employmentStatus,
            LocalDate startDate) {
        super(firstName, lastName, email, phoneNumber);
        this.clinicianId = clinicianId;
        this.title = title;
        this.speciality = speciality;
        this.gmcNumber = gmcNumber;
        this.workplaceId = workplaceId;
        this.workplaceType = workplaceType;
        this.employmentStatus = employmentStatus;
        this.startDate = startDate;
    }

    // Default constructor
    public Clinician() {
        super();
    }

    // Getters and Setters
    public String getClinicianId() {
        return clinicianId;
    }

    public void setClinicianId(String clinicianId) {
        this.clinicianId = clinicianId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public String getGmcNumber() {
        return gmcNumber;
    }

    public void setGmcNumber(String gmcNumber) {
        this.gmcNumber = gmcNumber;
    }

    public String getWorkplaceId() {
        return workplaceId;
    }

    public void setWorkplaceId(String workplaceId) {
        this.workplaceId = workplaceId;
    }

    public String getWorkplaceType() {
        return workplaceType;
    }

    public void setWorkplaceType(String workplaceType) {
        this.workplaceType = workplaceType;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public String getFullName() {
        return title + " " + super.getFullName();
    }

    @Override
    public String toString() {
        return clinicianId + " - " + getFullName() + " (" + speciality + ")";
    }
}

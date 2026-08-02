package com.pharmacy.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(name = "file_url", nullable = false)
    private String fileUrl;

    @Column(name = "verified_status", nullable = false, length = 20)
    private String verifiedStatus = "PENDING"; // PENDING, APPROVED, REJECTED

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "verified_by")
    private Pharmacist verifiedBy;

    @Column(name = "uploaded_date", nullable = false)
    private LocalDateTime uploadedDate = LocalDateTime.now();

    // Constructors
    public Prescription() {
    }

    public Prescription(Patient patient, String fileUrl) {
        this.patient = patient;
        this.fileUrl = fileUrl;
        this.verifiedStatus = "PENDING";
        this.uploadedDate = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getVerifiedStatus() {
        return verifiedStatus;
    }

    public void setVerifiedStatus(String verifiedStatus) {
        this.verifiedStatus = verifiedStatus;
    }

    public Pharmacist getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(Pharmacist verifiedBy) {
        this.verifiedBy = verifiedBy;
    }

    public LocalDateTime getUploadedDate() {
        return uploadedDate;
    }

    public void setUploadedDate(LocalDateTime uploadedDate) {
        this.uploadedDate = uploadedDate;
    }
}

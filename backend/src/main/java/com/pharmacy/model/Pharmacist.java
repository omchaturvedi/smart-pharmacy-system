package com.pharmacy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pharmacists")
@PrimaryKeyJoinColumn(name = "id")
public class Pharmacist extends User {

    @Column(name = "license_number", nullable = false, unique = true, length = 50)
    private String licenseNumber;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pharmacy_id")
    private Pharmacy pharmacy;

    // Constructors
    public Pharmacist() {
        super();
    }

    public Pharmacist(String username, String password, String name, String email, String contact,
                      String licenseNumber, Pharmacy pharmacy) {
        super(username, password, name, email, contact, UserRole.PHARMACIST);
        this.licenseNumber = licenseNumber;
        this.pharmacy = pharmacy;
    }

    // Getters and Setters (Encapsulation)
    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public Pharmacy getPharmacy() {
        return pharmacy;
    }

    public void setPharmacy(Pharmacy pharmacy) {
        this.pharmacy = pharmacy;
    }
}

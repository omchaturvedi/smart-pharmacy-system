package com.pharmacy.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "pharmacy_medicine_price")
public class PharmacyMedicine {

    @EmbeddedId
    private PharmacyMedicineId id;

    @ManyToOne(fetch = FetchType.EAGER)
    @MapsId("pharmacyId")
    @JoinColumn(name = "pharmacy_id")
    private Pharmacy pharmacy;

    @ManyToOne(fetch = FetchType.EAGER)
    @MapsId("medicineId")
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "stock_available", nullable = false)
    private Integer stockAvailable = 0;

    // Constructors
    public PharmacyMedicine() {
    }

    public PharmacyMedicine(Pharmacy pharmacy, Medicine medicine, BigDecimal price, Integer stockAvailable) {
        this.pharmacy = pharmacy;
        this.medicine = medicine;
        this.price = price;
        this.stockAvailable = stockAvailable;
        this.id = new PharmacyMedicineId(pharmacy.getId(), medicine.getId());
    }

    // Getters and Setters
    public PharmacyMedicineId getId() {
        return id;
    }

    public void setId(PharmacyMedicineId id) {
        this.id = id;
    }

    public Pharmacy getPharmacy() {
        return pharmacy;
    }

    public void setPharmacy(Pharmacy pharmacy) {
        this.pharmacy = pharmacy;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public void setMedicine(Medicine medicine) {
        this.medicine = medicine;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockAvailable() {
        return stockAvailable;
    }

    public void setStockAvailable(Integer stockAvailable) {
        this.stockAvailable = stockAvailable;
    }
}

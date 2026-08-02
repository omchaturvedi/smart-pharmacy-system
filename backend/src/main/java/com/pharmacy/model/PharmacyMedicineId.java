package com.pharmacy.model;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

@Embeddable
public class PharmacyMedicineId implements Serializable {

    private Long pharmacyId;
    private Long medicineId;

    public PharmacyMedicineId() {
    }

    public PharmacyMedicineId(Long pharmacyId, Long medicineId) {
        this.pharmacyId = pharmacyId;
        this.medicineId = medicineId;
    }

    // Getters and Setters
    public Long getPharmacyId() {
        return pharmacyId;
    }

    public void setPharmacyId(Long pharmacyId) {
        this.pharmacyId = pharmacyId;
    }

    public Long getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(Long medicineId) {
        this.medicineId = medicineId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PharmacyMedicineId that = (PharmacyMedicineId) o;
        return Objects.equals(pharmacyId, that.pharmacyId) &&
               Objects.equals(medicineId, that.medicineId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pharmacyId, medicineId);
    }
}

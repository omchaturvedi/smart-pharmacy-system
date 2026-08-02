package com.pharmacy.service;

import com.pharmacy.model.Medicine;
import com.pharmacy.model.PharmacyMedicine;
import java.util.List;

public interface MedicineService {
    List<Medicine> findAll();
    Medicine findById(Long id);
    List<PharmacyMedicine> findPricesForMedicine(Long medicineId);
}

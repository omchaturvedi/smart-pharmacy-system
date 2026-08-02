package com.pharmacy.service;

import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.model.Medicine;
import com.pharmacy.model.PharmacyMedicine;
import com.pharmacy.repository.MedicineRepository;
import com.pharmacy.repository.PharmacyMedicineRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;
    private final PharmacyMedicineRepository pharmacyMedicineRepository;

    public MedicineServiceImpl(MedicineRepository medicineRepository,
                               PharmacyMedicineRepository pharmacyMedicineRepository) {
        this.medicineRepository = medicineRepository;
        this.pharmacyMedicineRepository = pharmacyMedicineRepository;
    }

    @Override
    public List<Medicine> findAll() {
        return medicineRepository.findAll();
    }

    @Override
    public Medicine findById(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with ID: " + id));
    }

    @Override
    public List<PharmacyMedicine> findPricesForMedicine(Long medicineId) {
        // Ensure medicine exists first
        findById(medicineId);
        return pharmacyMedicineRepository.findByMedicineId(medicineId);
    }
}

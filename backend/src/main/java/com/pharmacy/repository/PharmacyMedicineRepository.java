package com.pharmacy.repository;

import com.pharmacy.model.PharmacyMedicine;
import com.pharmacy.model.PharmacyMedicineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PharmacyMedicineRepository extends JpaRepository<PharmacyMedicine, PharmacyMedicineId> {

    @Query("SELECT pm FROM PharmacyMedicine pm WHERE pm.id.medicineId = :medicineId")
    List<PharmacyMedicine> findByMedicineId(@Param("medicineId") Long medicineId);

    @Query("SELECT pm FROM PharmacyMedicine pm WHERE pm.id.pharmacyId = :pharmacyId")
    List<PharmacyMedicine> findByPharmacyId(@Param("pharmacyId") Long pharmacyId);
}

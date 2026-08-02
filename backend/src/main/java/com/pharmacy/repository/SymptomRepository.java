package com.pharmacy.repository;

import com.pharmacy.model.Symptom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SymptomRepository extends JpaRepository<Symptom, Long> {
    List<Symptom> findByPatientIdOrderByDateRecordedDesc(Long patientId);
}

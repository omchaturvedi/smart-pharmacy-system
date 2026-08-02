package com.pharmacy.repository;

import com.pharmacy.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByPatientIdOrderByOrderDateDesc(Long patientId);
    List<Order> findByPharmacyIdOrderByOrderDateDesc(Long pharmacyId);
}

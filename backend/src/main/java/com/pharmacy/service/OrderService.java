package com.pharmacy.service;

import com.pharmacy.dto.OrderRequest;
import com.pharmacy.model.Order;
import com.pharmacy.model.Prescription;
import java.util.List;

public interface OrderService {
    Order createOrder(Long patientId, OrderRequest request);
    Order findById(Long id);
    List<Order> findByPatient(Long patientId);
    List<Order> findByPharmacy(Long pharmacyId);
    Order updateOrderStatus(Long orderId, String status, Long pharmacistId);
    
    // Prescription management
    Prescription uploadPrescription(Long patientId, String fileUrl);
    Prescription verifyPrescription(Long prescriptionId, String status, Long pharmacistId);
    List<Prescription> getPendingPrescriptions();
}

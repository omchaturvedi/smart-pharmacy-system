package com.pharmacy.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponse {

    private Long orderId;
    private Long patientId;
    private String patientName;
    private Long medicineId;
    private String medicineName;
    private Long pharmacyId;
    private String pharmacyName;
    private String status;
    private BigDecimal price;
    private Boolean requiresPrescription;
    private Integer deliveryTimeEstimate;
    private LocalDateTime orderDate;

    public OrderResponse() {
    }

    public OrderResponse(Long orderId, Long patientId, String patientName, Long medicineId, String medicineName,
                         Long pharmacyId, String pharmacyName, String status, BigDecimal price,
                         Boolean requiresPrescription, Integer deliveryTimeEstimate, LocalDateTime orderDate) {
        this.orderId = orderId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.pharmacyId = pharmacyId;
        this.pharmacyName = pharmacyName;
        this.status = status;
        this.price = price;
        this.requiresPrescription = requiresPrescription;
        this.deliveryTimeEstimate = deliveryTimeEstimate;
        this.orderDate = orderDate;
    }

    // Getters and Setters
    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Long getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(Long medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public Long getPharmacyId() {
        return pharmacyId;
    }

    public void setPharmacyId(Long pharmacyId) {
        this.pharmacyId = pharmacyId;
    }

    public String getPharmacyName() {
        return pharmacyName;
    }

    public void setPharmacyName(String pharmacyName) {
        this.pharmacyName = pharmacyName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getRequiresPrescription() {
        return requiresPrescription;
    }

    public void setRequiresPrescription(Boolean requiresPrescription) {
        this.requiresPrescription = requiresPrescription;
    }

    public Integer getDeliveryTimeEstimate() {
        return deliveryTimeEstimate;
    }

    public void setDeliveryTimeEstimate(Integer deliveryTimeEstimate) {
        this.deliveryTimeEstimate = deliveryTimeEstimate;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
}

package com.pharmacy.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BillResponse {

    private Long billId;
    private Long orderId;
    private String patientName;
    private String patientAddress;
    private String patientContact;
    private String medicineName;
    private String composition;
    private String pharmacyName;
    private String pharmacyLocation;
    private BigDecimal totalAmount;
    private LocalDateTime generatedDate;
    private String pdfUrl;

    public BillResponse() {
    }

    public BillResponse(Long billId, Long orderId, String patientName, String patientAddress, String patientContact,
                        String medicineName, String composition, String pharmacyName, String pharmacyLocation,
                        BigDecimal totalAmount, LocalDateTime generatedDate, String pdfUrl) {
        this.billId = billId;
        this.orderId = orderId;
        this.patientName = patientName;
        this.patientAddress = patientAddress;
        this.patientContact = patientContact;
        this.medicineName = medicineName;
        this.composition = composition;
        this.pharmacyName = pharmacyName;
        this.pharmacyLocation = pharmacyLocation;
        this.totalAmount = totalAmount;
        this.generatedDate = generatedDate;
        this.pdfUrl = pdfUrl;
    }

    // Getters and Setters
    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientAddress() {
        return patientAddress;
    }

    public void setPatientAddress(String patientAddress) {
        this.patientAddress = patientAddress;
    }

    public String getPatientContact() {
        return patientContact;
    }

    public void setPatientContact(String patientContact) {
        this.patientContact = patientContact;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getComposition() {
        return composition;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public String getPharmacyName() {
        return pharmacyName;
    }

    public void setPharmacyName(String pharmacyName) {
        this.pharmacyName = pharmacyName;
    }

    public String getPharmacyLocation() {
        return pharmacyLocation;
    }

    public void setPharmacyLocation(String pharmacyLocation) {
        this.pharmacyLocation = pharmacyLocation;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }
}

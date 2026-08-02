package com.pharmacy.controller;

import com.pharmacy.model.PharmacyMedicine;
import com.pharmacy.service.MedicineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pharmacies")
@Tag(name = "Pharmacy & Comparisons", description = "Endpoints to compare prices and stock levels across pharmacies")
public class PharmacyController {

    private final MedicineService medicineService;

    public PharmacyController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @GetMapping("/compare")
    @Operation(summary = "Compare medicine pricing, stock, and delivery times across pharmacies")
    public ResponseEntity<List<PharmacyComparisonDto>> comparePharmacies(@RequestParam Long medicineId) {
        List<PharmacyMedicine> list = medicineService.findPricesForMedicine(medicineId);

        List<PharmacyComparisonDto> comparison = list.stream().map(pm -> new PharmacyComparisonDto(
                pm.getPharmacy().getId(),
                pm.getPharmacy().getName(),
                pm.getPharmacy().getLocation(),
                pm.getPrice(),
                pm.getStockAvailable(),
                pm.getPharmacy().getDeliveryTimeEstimate()
        )).collect(Collectors.toList());

        return ResponseEntity.ok(comparison);
    }

    // Direct Inner DTO for clean mappings
    public static class PharmacyComparisonDto {
        private Long pharmacyId;
        private String pharmacyName;
        private String location;
        private BigDecimal price;
        private Integer stockAvailable;
        private Integer deliveryTimeEstimate;

        public PharmacyComparisonDto() {
        }

        public PharmacyComparisonDto(Long pharmacyId, String pharmacyName, String location,
                                     BigDecimal price, Integer stockAvailable, Integer deliveryTimeEstimate) {
            this.pharmacyId = pharmacyId;
            this.pharmacyName = pharmacyName;
            this.location = location;
            this.price = price;
            this.stockAvailable = stockAvailable;
            this.deliveryTimeEstimate = deliveryTimeEstimate;
        }

        // Getters and Setters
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

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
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

        public Integer getDeliveryTimeEstimate() {
            return deliveryTimeEstimate;
        }

        public void setDeliveryTimeEstimate(Integer deliveryTimeEstimate) {
            this.deliveryTimeEstimate = deliveryTimeEstimate;
        }
    }
}

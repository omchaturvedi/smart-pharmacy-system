package com.pharmacy.controller;

import com.pharmacy.model.Prescription;
import com.pharmacy.model.User;
import com.pharmacy.service.OrderService;
import com.pharmacy.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
@Tag(name = "Prescription Verification", description = "Endpoints to upload and verify digital prescriptions")
public class PrescriptionController {

    private final OrderService orderService;
    private final UserService userService;

    public PrescriptionController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    @PostMapping("/upload")
    @Operation(summary = "Upload a digital prescription (takes a file URL in JSON)")
    public ResponseEntity<Prescription> uploadPrescription(@RequestBody Map<String, String> body, Principal principal) {
        String fileUrl = body.getOrDefault("fileUrl", "/uploads/prescription_default.png");
        User user = userService.findByUsername(principal.getName());
        Prescription prescription = orderService.uploadPrescription(user.getId(), fileUrl);
        return ResponseEntity.ok(prescription);
    }

    @GetMapping("/pending")
    @Operation(summary = "List all pending prescriptions (for pharmacists)")
    public ResponseEntity<List<Prescription>> getPendingPrescriptions() {
        List<Prescription> list = orderService.getPendingPrescriptions();
        return ResponseEntity.ok(list);
    }

    @PostMapping("/verify")
    @Operation(summary = "Approve or Reject a prescription (for pharmacists)")
    public ResponseEntity<Prescription> verifyPrescription(
            @RequestBody Map<String, Object> body,
            Principal principal) {
        
        Long prescriptionId = Long.valueOf(body.get("prescriptionId").toString());
        String status = body.get("status").toString();

        User user = userService.findByUsername(principal.getName());
        Prescription prescription = orderService.verifyPrescription(prescriptionId, status, user.getId());
        return ResponseEntity.ok(prescription);
    }
}

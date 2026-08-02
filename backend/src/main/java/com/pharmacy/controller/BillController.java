package com.pharmacy.controller;

import com.pharmacy.dto.BillResponse;
import com.pharmacy.service.BillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bills")
@Tag(name = "Bills & Invoices", description = "Endpoints to fetch generated invoice sheets")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Get the bill details for a completed order")
    public ResponseEntity<BillResponse> getBill(@PathVariable Long orderId) {
        BillResponse response = billService.getBillByOrderId(orderId);
        return ResponseEntity.ok(response);
    }
}

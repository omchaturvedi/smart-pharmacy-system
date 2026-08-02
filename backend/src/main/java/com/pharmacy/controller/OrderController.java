package com.pharmacy.controller;

import com.pharmacy.dto.OrderRequest;
import com.pharmacy.dto.OrderResponse;
import com.pharmacy.model.Order;
import com.pharmacy.model.PharmacyMedicine;
import com.pharmacy.model.PharmacyMedicineId;
import com.pharmacy.model.User;
import com.pharmacy.repository.PharmacyMedicineRepository;
import com.pharmacy.service.OrderService;
import com.pharmacy.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders & Deliveries", description = "Endpoints to place, track, and update orders")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
    private final PharmacyMedicineRepository pharmacyMedicineRepository;

    public OrderController(OrderService orderService,
                           UserService userService,
                           PharmacyMedicineRepository pharmacyMedicineRepository) {
        this.orderService = orderService;
        this.userService = userService;
        this.pharmacyMedicineRepository = pharmacyMedicineRepository;
    }

    @PostMapping
    @Operation(summary = "Place a new medicine order")
    public ResponseEntity<OrderResponse> placeOrder(@Valid @RequestBody OrderRequest request, Principal principal) {
        User user = userService.findByUsername(principal.getName());
        Order order = orderService.createOrder(user.getId(), request);
        return new ResponseEntity<>(mapToResponse(order), HttpStatus.CREATED);
    }

    @GetMapping("/patient")
    @Operation(summary = "List all orders placed by the logged-in patient")
    public ResponseEntity<List<OrderResponse>> getPatientOrders(Principal principal) {
        User user = userService.findByUsername(principal.getName());
        List<Order> orders = orderService.findByPatient(user.getId());
        List<OrderResponse> responses = orders.stream().map(this::mapToResponse).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/pharmacy/{pharmacyId}")
    @Operation(summary = "List all orders received by a specific pharmacy (for pharmacists)")
    public ResponseEntity<List<OrderResponse>> getPharmacyOrders(@PathVariable Long pharmacyId) {
        List<Order> orders = orderService.findByPharmacy(pharmacyId);
        List<OrderResponse> responses = orders.stream().map(this::mapToResponse).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}/track")
    @Operation(summary = "Get the current tracking status of an order")
    public ResponseEntity<OrderResponse> trackOrder(@PathVariable Long id) {
        Order order = orderService.findById(id);
        return ResponseEntity.ok(mapToResponse(order));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update the status of an order (e.g. SHIPPED, DELIVERED) (for pharmacists)")
    public ResponseEntity<OrderResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            Principal principal) {
        
        User user = userService.findByUsername(principal.getName());
        Order order = orderService.updateOrderStatus(id, status, user.getId());
        return ResponseEntity.ok(mapToResponse(order));
    }

    private OrderResponse mapToResponse(Order order) {
        BigDecimal price = BigDecimal.ZERO;
        
        // Lookup price for this pharmacy/medicine pair
        PharmacyMedicineId linkId = new PharmacyMedicineId(order.getPharmacy().getId(), order.getMedicine().getId());
        PharmacyMedicine link = pharmacyMedicineRepository.findById(linkId).orElse(null);
        if (link != null) {
            price = link.getPrice();
        }

        return new OrderResponse(
                order.getId(),
                order.getPatient().getId(),
                order.getPatient().getName(),
                order.getMedicine().getId(),
                order.getMedicine().getName(),
                order.getPharmacy().getId(),
                order.getPharmacy().getName(),
                order.getStatus().name(),
                price,
                order.getMedicine().getRequiresPrescription(),
                order.getPharmacy().getDeliveryTimeEstimate(),
                order.getOrderDate()
        );
    }
}

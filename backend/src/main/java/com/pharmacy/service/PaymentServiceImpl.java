package com.pharmacy.service;

import com.pharmacy.dto.PaymentRequest;
import com.pharmacy.exception.BadRequestException;
import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.model.*;
import com.pharmacy.repository.BillRepository;
import com.pharmacy.repository.OrderRepository;
import com.pharmacy.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final BillRepository billRepository;
    private final List<NotificationService> notificationServices;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
                              OrderRepository orderRepository,
                              BillRepository billRepository,
                              List<NotificationService> notificationServices) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.billRepository = billRepository;
        this.notificationServices = notificationServices;
    }

    @Override
    @Transactional
    public Payment processPayment(PaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + request.getOrderId()));

        if (order.getStatus() != OrderStatus.PLACED) {
            throw new BadRequestException("Payment has already been processed or order is invalid.");
        }

        // Mock payment process (always completes successfully if request is valid)
        Payment payment = new Payment(
                order,
                request.getAmount(),
                request.getPaymentMethod(),
                "COMPLETED"
        );
        Payment savedPayment = paymentRepository.save(payment);

        // 1. Update Order Status to CONFIRMED
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);

        // 2. Generate and Save Bill
        Bill bill = new Bill(order, request.getAmount());
        // Mock a downloadable invoice pdf url
        bill.setPdfUrl("/api/bills/" + order.getId() + "/download");
        billRepository.save(bill);

        // 3. Notify user polymorphically
        sendNotifications(order.getPatient(), "Payment of $" + request.getAmount() + " completed successfully for Order #" + order.getId() + ". Invoice generated!");

        return savedPayment;
    }

    @Override
    public Payment findByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment record not found for Order ID: " + orderId));
    }

    private void sendNotifications(User recipient, String message) {
        for (NotificationService notificationService : notificationServices) {
            try {
                notificationService.sendNotification(recipient, message);
            } catch (Exception e) {
                System.err.println("Failed to send notification: " + e.getMessage());
            }
        }
    }
}

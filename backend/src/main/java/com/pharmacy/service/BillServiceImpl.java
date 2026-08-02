package com.pharmacy.service;

import com.pharmacy.dto.BillResponse;
import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.model.Bill;
import com.pharmacy.model.Order;
import com.pharmacy.repository.BillRepository;
import org.springframework.stereotype.Service;

@Service
public class BillServiceImpl implements BillService {

    private final BillRepository billRepository;

    public BillServiceImpl(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @Override
    public final BillResponse getBillByOrderId(Long orderId) {
        Bill bill = billRepository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found for Order ID: " + orderId));

        Order order = bill.getOrder();

        return new BillResponse(
                bill.getId(),
                order.getId(),
                order.getPatient().getName(),
                order.getPatient().getAddress(),
                order.getPatient().getContact(),
                order.getMedicine().getName(),
                order.getMedicine().getComposition(),
                order.getPharmacy().getName(),
                order.getPharmacy().getLocation(),
                bill.getTotalAmount(),
                bill.getGeneratedDate(),
                bill.getPdfUrl()
        );
    }
}

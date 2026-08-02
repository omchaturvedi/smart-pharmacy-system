package com.pharmacy.service;

import com.pharmacy.dto.BillResponse;

public interface BillService {
    BillResponse getBillByOrderId(Long orderId);
}

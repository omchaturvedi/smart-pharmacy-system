package com.pharmacy.service;

import com.pharmacy.dto.OrderRequest;
import com.pharmacy.exception.BadRequestException;
import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.model.*;
import com.pharmacy.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PatientRepository patientRepository;
    private final MedicineRepository medicineRepository;
    private final PharmacyRepository pharmacyRepository;
    private final PharmacistRepository pharmacistRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final PharmacyMedicineRepository pharmacyMedicineRepository;
    private final List<NotificationService> notificationServices; // Polymorphic injection

    public OrderServiceImpl(OrderRepository orderRepository,
                            PatientRepository patientRepository,
                            MedicineRepository medicineRepository,
                            PharmacyRepository pharmacyRepository,
                            PharmacistRepository pharmacistRepository,
                            PrescriptionRepository prescriptionRepository,
                            PharmacyMedicineRepository pharmacyMedicineRepository,
                            List<NotificationService> notificationServices) {
        this.orderRepository = orderRepository;
        this.patientRepository = patientRepository;
        this.medicineRepository = medicineRepository;
        this.pharmacyRepository = pharmacyRepository;
        this.pharmacistRepository = pharmacistRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.pharmacyMedicineRepository = pharmacyMedicineRepository;
        this.notificationServices = notificationServices;
    }

    @Override
    @Transactional
    public Order createOrder(Long patientId, OrderRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));

        Medicine medicine = medicineRepository.findById(request.getMedicineId())
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with ID: " + request.getMedicineId()));

        Pharmacy pharmacy = pharmacyRepository.findById(request.getPharmacyId())
                .orElseThrow(() -> new ResourceNotFoundException("Pharmacy not found with ID: " + request.getPharmacyId()));

        // 1. Digital Prescription Check
        if (Boolean.TRUE.equals(medicine.getRequiresPrescription())) {
            List<Prescription> prescriptions = prescriptionRepository.findByPatientIdOrderByUploadedDateDesc(patientId);
            boolean hasApprovedPrescription = prescriptions.stream()
                    .anyMatch(p -> "APPROVED".equalsIgnoreCase(p.getVerifiedStatus()));

            if (!hasApprovedPrescription) {
                throw new BadRequestException("This medicine (" + medicine.getName() + ") requires a verified prescription. Please upload your prescription and wait for pharmacist approval.");
            }
        }

        // 2. Check stock and update
        PharmacyMedicineId linkId = new PharmacyMedicineId(pharmacy.getId(), medicine.getId());
        PharmacyMedicine stockInfo = pharmacyMedicineRepository.findById(linkId)
                .orElseThrow(() -> new BadRequestException("This medicine is not sold by the chosen pharmacy."));

        if (stockInfo.getStockAvailable() <= 0) {
            throw new BadRequestException("This medicine is currently out of stock at " + pharmacy.getName());
        }

        // Decrement stock
        stockInfo.setStockAvailable(stockInfo.getStockAvailable() - 1);
        pharmacyMedicineRepository.save(stockInfo);

        // 3. Save Order
        Order order = new Order(patient, medicine, pharmacy);
        order.setStatus(OrderStatus.PLACED);
        Order savedOrder = orderRepository.save(order);

        // 4. Polymorphic notifications
        sendNotifications(patient, "Your order #" + savedOrder.getId() + " for " + medicine.getName() + " has been placed successfully!");

        return savedOrder;
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
    }

    @Override
    public List<Order> findByPatient(Long patientId) {
        return orderRepository.findByPatientIdOrderByOrderDateDesc(patientId);
    }

    @Override
    public List<Order> findByPharmacy(Long pharmacyId) {
        return orderRepository.findByPharmacyIdOrderByOrderDateDesc(pharmacyId);
    }

    @Override
    @Transactional
    public Order updateOrderStatus(Long orderId, String status, Long pharmacistId) {
        Order order = findById(orderId);
        
        // Ensure pharmacist is updating it
        Pharmacist pharmacist = pharmacistRepository.findById(pharmacistId)
                .orElseThrow(() -> new ResourceNotFoundException("Pharmacist not found with ID: " + pharmacistId));

        OrderStatus newStatus;
        try {
            newStatus = OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid order status: " + status);
        }

        order.setStatus(newStatus);
        Order updated = orderRepository.save(order);

        // Notify patient polymorphically
        sendNotifications(order.getPatient(), "Your order #" + order.getId() + " status updated to: " + newStatus.name());

        return updated;
    }

    @Override
    @Transactional
    public Prescription uploadPrescription(Long patientId, String fileUrl) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));

        Prescription prescription = new Prescription(patient, fileUrl);
        prescription.setVerifiedStatus("PENDING");
        Prescription saved = prescriptionRepository.save(prescription);

        sendNotifications(patient, "Prescription uploaded successfully. Pending verification from our pharmacists.");

        return saved;
    }

    @Override
    @Transactional
    public Prescription verifyPrescription(Long prescriptionId, String status, Long pharmacistId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with ID: " + prescriptionId));

        Pharmacist pharmacist = pharmacistRepository.findById(pharmacistId)
                .orElseThrow(() -> new ResourceNotFoundException("Pharmacist not found with ID: " + pharmacistId));

        String upperStatus = status.toUpperCase();
        if (!"APPROVED".equals(upperStatus) && !"REJECTED".equals(upperStatus)) {
            throw new BadRequestException("Prescription status must be APPROVED or REJECTED");
        }

        prescription.setVerifiedStatus(upperStatus);
        prescription.setVerifiedBy(pharmacist);
        Prescription updated = prescriptionRepository.save(prescription);

        sendNotifications(prescription.getPatient(), "Your prescription uploaded on " + 
                prescription.getUploadedDate().toString() + " has been " + upperStatus);

        return updated;
    }

    @Override
    public List<Prescription> getPendingPrescriptions() {
        return prescriptionRepository.findByVerifiedStatus("PENDING");
    }

    // Dynamic notification dispatch looping through all implementations (Polymorphism)
    private void sendNotifications(User recipient, String message) {
        for (NotificationService notificationService : notificationServices) {
            try {
                notificationService.sendNotification(recipient, message);
            } catch (Exception e) {
                // Log and swallow so one failing service doesn't break transaction
                System.err.println("Failed to send notification via " + notificationService.getChannel() + ": " + e.getMessage());
            }
        }
    }
}

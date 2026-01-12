package com.eventplanner.payment.controller;

import com.eventplanner.payment.entity.Payment;
import com.eventplanner.payment.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    /**
     * GEREKSİNİM: Ödeme işlemlerini yönetir (Handles payments) [cite: 71]
     * POST http://localhost:8083/api/payments/process
     */
    @PostMapping("/process")
    public ResponseEntity<Payment> process(@RequestBody Map<String, Object> req) {
        // JSON'dan verileri alıyoruz
        Long bookingId = Long.valueOf(req.get("bookingId").toString());
        Double amount = Double.valueOf(req.get("amount").toString());

        // Servis katmanında doğrulama ve kayıt yapılır [cite: 81]
        return ResponseEntity.ok(service.processPayment(bookingId, amount));
    }

    /**
     * GEREKSİNİM: İşlem geçmişini döndürür (Stores transaction history) [cite: 71]
     * GET http://localhost:8083/api/payments/history
     */
    @GetMapping("/history")
    public ResponseEntity<List<Payment>> getHistory() {
        return ResponseEntity.ok(service.getAllPayments());
    }
}
package com.eventplanner.payment.service;

import com.eventplanner.payment.entity.Payment;
import com.eventplanner.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    // GEREKSİNİM: Basit ödeme doğrulaması ve işlem kaydı [cite: 81]
    public Payment processPayment(Long bookingId, double amount) {
        Payment payment = new Payment();
        payment.setBookingId(bookingId);
        payment.setAmount(amount);

        // GEREKSİNİM: Basit doğrulama (0'dan büyükse SUCCESS) [cite: 81]
        if (amount > 0) {
            payment.setStatus("SUCCESS");
        } else {
            payment.setStatus("FAILED");
        }

        // GEREKSİNİM: İşlem kaydını veritabanına kaydetme [cite: 71]
        return repository.save(payment);
    }

    // GEREKSİNİM: İşlem geçmişini saklama ve listeleme
    public List<Payment> getAllPayments() {
        return repository.findAll();
    }
}
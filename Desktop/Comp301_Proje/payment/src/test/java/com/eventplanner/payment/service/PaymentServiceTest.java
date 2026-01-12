package com.eventplanner.payment.service;

import com.eventplanner.payment.entity.Payment;
import com.eventplanner.payment.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // Mockito'yu JUnit ile bağlar
public class PaymentServiceTest {

    @Mock
    private PaymentRepository repository; // Gerçek DB yerine sahte (mock) repo

    @InjectMocks
    private PaymentService paymentService; // Test edeceğimiz asıl sınıf

    @Test
    void testProcessPayment_Success() {
        // Hazırlık (Arrange)
        Payment mockPayment = new Payment();
        mockPayment.setAmount(100.0);
        mockPayment.setStatus("SUCCESS");

        when(repository.save(any(Payment.class))).thenReturn(mockPayment);

        // Çalıştırma (Act)
        Payment result = paymentService.processPayment(1L, 100.0);

        // Doğrulama (Assert)
        assertEquals("SUCCESS", result.getStatus(), "Miktar pozitifse SUCCESS dönmeli");
        assertNotNull(result);
    }

    @Test
    void testProcessPayment_Failed() {
        // Hazırlık
        Payment mockPayment = new Payment();
        mockPayment.setAmount(-50.0);
        mockPayment.setStatus("FAILED");

        when(repository.save(any(Payment.class))).thenReturn(mockPayment);

        // Çalıştırma
        Payment result = paymentService.processPayment(1L, -50.0);

        // Doğrulama
        assertEquals("FAILED", result.getStatus(), "Miktar negatifse FAILED dönmeli");
    }

    @Test
    void testGetAllPayments() {
        // Hazırlık [cite: 95]
        Payment p1 = new Payment();
        Payment p2 = new Payment();
        when(repository.findAll()).thenReturn(Arrays.asList(p1, p2));

        // Çalıştırma
        List<Payment> history = paymentService.getAllPayments();

        // Doğrulama
        assertEquals(2, history.size(), "Geçmiş listesi doğru sayıda kayıt dönmeli");
    }
}
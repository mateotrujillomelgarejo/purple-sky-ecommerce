package com.purplesky.payment.controller;

import com.purplesky.payment.model.Payment;
import com.purplesky.payment.service.PaymentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService service;
    public PaymentController(PaymentService service){ this.service = service;}

    @PostMapping("/guest")
    public Payment createGuestPayment(@Valid @RequestBody Payment payment){
        payment.setPaidAt(new Date());
        payment.setStatus("COMPLETADO");
        return service.savePayment(payment);
    }

    @GetMapping("/guest/{email}")
    public List<Payment> getPaymentsByGuestEmail(@PathVariable String email){
        return service.findByGuestEmail(email);
    }

    @GetMapping public List<Payment> getPayments(){ return service.getAllPayments();}
    @GetMapping("/{id}") public Payment getPayment(@PathVariable Long id){ return service.getPayment(id);}
    @DeleteMapping("/{id}") public void deletePayment(@PathVariable Long id){ service.deletePayment(id);}
}
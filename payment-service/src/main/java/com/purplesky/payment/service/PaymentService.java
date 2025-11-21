package com.purplesky.payment.service;

import com.purplesky.payment.model.Payment;
import com.purplesky.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository repo;
    public PaymentService(PaymentRepository repo){ this.repo = repo;}
    public List<Payment> getAllPayments(){ return repo.findAll();}
    public Payment getPayment(Long id){ return repo.findById(id).orElse(null);}
    public List<Payment> findByGuestEmail(String email){ return repo.findByGuestEmail(email);}
    public Payment savePayment(Payment payment){ return repo.save(payment);}
    public void deletePayment(Long id){ repo.deleteById(id);}
}
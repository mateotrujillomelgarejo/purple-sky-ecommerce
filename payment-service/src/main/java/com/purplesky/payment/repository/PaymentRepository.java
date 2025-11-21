package main.java.com.purplesky.payment.repository;

import com.purplesky.payment.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByGuestEmail(String guestEmail);
}
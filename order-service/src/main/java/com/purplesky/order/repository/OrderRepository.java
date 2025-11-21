package main.java.com.purplesky.order.repository;

import com.purplesky.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByGuestEmail(String guestEmail);
}
package ua.smachnobox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.smachnobox.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<Order> findAllByOrderByCreatedAtDesc();
}

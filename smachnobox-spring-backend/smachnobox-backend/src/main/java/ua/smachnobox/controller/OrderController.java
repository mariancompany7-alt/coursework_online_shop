package ua.smachnobox.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ua.smachnobox.dto.OrderRequest;
import ua.smachnobox.dto.StatusUpdateRequest;
import ua.smachnobox.model.Box;
import ua.smachnobox.model.Order;
import ua.smachnobox.model.OrderItem;
import ua.smachnobox.model.User;
import ua.smachnobox.model.enums.PaymentMethod;
import ua.smachnobox.model.enums.PaymentStatus;
import ua.smachnobox.model.enums.Role;
import ua.smachnobox.repository.BoxRepository;
import ua.smachnobox.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final BoxRepository boxRepository;

    public OrderController(OrderRepository orderRepository, BoxRepository boxRepository) {
        this.orderRepository = orderRepository;
        this.boxRepository = boxRepository;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@AuthenticationPrincipal User currentUser, @RequestBody OrderRequest req) {
        if (currentUser.getRole() == Role.admin) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Адміністратори не можуть оформлювати замовлення як клієнти."));
        }

        Order order = new Order();
        order.setUser(currentUser);
        order.setDeliveryAddress(req.deliveryAddress());
        order.setTotalAmount(req.totalAmount());
        order.setPaymentMethod(req.paymentMethod() != null ? req.paymentMethod() : PaymentMethod.cash);
        order.setPaymentStatus(req.paymentStatus() != null ? req.paymentStatus() : PaymentStatus.pending);

        List<OrderItem> orderItems = new ArrayList<>();
        if (req.items() != null) {
            for (OrderRequest.OrderItemRequest itemReq : req.items()) {
                Box box = boxRepository.findById(itemReq.boxId())
                        .orElseThrow(() -> new IllegalArgumentException("Бокс з id=" + itemReq.boxId() + " не знайдено"));
                OrderItem item = new OrderItem();
                item.setOrder(order);
                item.setBox(box);
                item.setQuantity(itemReq.quantity() != null ? itemReq.quantity() : 1);
                item.setPrice(itemReq.price() != null ? itemReq.price() : box.getPrice());
                orderItems.add(item);
            }
        }
        order.setItems(orderItems);

        return ResponseEntity.status(HttpStatus.CREATED).body(orderRepository.save(order));
    }

    @GetMapping("/myorders")
    public ResponseEntity<List<Order>> getUserOrders(@AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(orderRepository.findByUserIdOrderByCreatedAtDesc(currentUser.getId()));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderRepository.findAllByOrderByCreatedAtDesc());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest req) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Замовлення не знайдено"));
        }
        order.setStatus(req.status());
        return ResponseEntity.ok(orderRepository.save(order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
        if (!orderRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Замовлення не знайдено"));
        }
        orderRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Замовлення успішно видалено"));
    }
}

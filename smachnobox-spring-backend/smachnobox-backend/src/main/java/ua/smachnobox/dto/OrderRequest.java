package ua.smachnobox.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import ua.smachnobox.model.DeliveryAddress;
import ua.smachnobox.model.enums.PaymentMethod;
import ua.smachnobox.model.enums.PaymentStatus;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
    @JsonProperty("delivery_address") DeliveryAddress deliveryAddress,
    @JsonProperty("total_amount") BigDecimal totalAmount,
    @JsonProperty("payment_method") PaymentMethod paymentMethod,
    @JsonProperty("payment_status") PaymentStatus paymentStatus,
    List<OrderItemRequest> items
) {
    public record OrderItemRequest(
        @JsonProperty("box_id") Long boxId,
        Integer quantity,
        BigDecimal price
    ) {}
}

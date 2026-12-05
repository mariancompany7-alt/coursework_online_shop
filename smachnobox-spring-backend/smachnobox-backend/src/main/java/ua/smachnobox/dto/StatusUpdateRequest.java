package ua.smachnobox.dto;

import ua.smachnobox.model.enums.OrderStatus;

public record StatusUpdateRequest(OrderStatus status) {}

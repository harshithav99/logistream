package com.logistream.backend.order;

import java.time.Instant;

public record OrderResponse(
        Long id,
        String customerName,
        String pickUpAddress,
        String deliveryAddress,
        OrderStatus status,
        Long driverId,
        Instant createdAt,
        Instant updatedAt
) {
    public static OrderResponse from(Order o){
        return new OrderResponse(o.getId(), o.getCustomer_name(), o.getPickup_address(), o.getDelivery_address(), o.getStatus(),
                o.getDriver()==null?null:o.getDriver().getId(),o.getCreatedAt(),o.getUpdatedAt());
    }
}

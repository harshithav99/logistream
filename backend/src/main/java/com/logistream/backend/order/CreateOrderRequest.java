package com.logistream.backend.order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateOrderRequest(
    @NotNull @Size(max=100) String customerName,
    @NotNull @Size(max = 255) String pickUpAddress,
    @NotNull @Size(max = 255) String deliveryAddress
){}

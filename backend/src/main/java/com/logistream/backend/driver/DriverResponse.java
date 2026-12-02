package com.logistream.backend.driver;

import java.time.Instant;

public record DriverResponse (
    Long id,
    String name,
    String phone,
    DriverStatus driverStatus,
    Instant CreatedAt
) {
    public static DriverResponse from(Driver d){
    return new DriverResponse(d.getId(),d.getName(),d.getPhone(),d.getStatus(),d.getCreatedAt());
}
}

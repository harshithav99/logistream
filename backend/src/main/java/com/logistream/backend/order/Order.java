package com.logistream.backend.order;

import com.logistream.backend.driver.Driver;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String customer_name;

    @Column(nullable = false,length = 255)
    private String pickup_address;

    @Column(nullable = false,length = 255)
    private String delivery_address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private OrderStatus status=OrderStatus.PENDING;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @Version
    private Long version;

    @CreationTimestamp
    @Column(name="created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @CreationTimestamp
    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;
}

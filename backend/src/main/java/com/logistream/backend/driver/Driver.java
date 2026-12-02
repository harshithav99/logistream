package com.logistream.backend.driver;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;

@Entity
@Table(name= "drivers")
@Getter
@Setter
@NoArgsConstructor
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length=100)
    private String name;

    @Column(nullable = false,length = 20,unique = true)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private DriverStatus status=DriverStatus.AVAILABLE;

    @CreationTimestamp
    @Column(name="created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @CreationTimestamp
    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;




}

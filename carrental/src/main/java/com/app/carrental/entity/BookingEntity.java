package com.app.carrental.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserEntity user;

    @ManyToOne
    private CarEntity car;

    private LocalDate startDate;
    private LocalDate endDate;

    private Double totalPrice;

    private String status;  // BOOKED / RETURNED
}
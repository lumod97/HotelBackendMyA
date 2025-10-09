package com.m.a.hotel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private LocalDate issueDate;

    @ManyToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    @Positive
    private double amount;

    @NotBlank
    private String status;
}

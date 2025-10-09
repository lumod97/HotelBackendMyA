package com.m.a.hotel.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import jakarta.persistence.*;

@Entity
@Data
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String number;
    @NotBlank
    private String type;
    private boolean available;
    private double price;
}

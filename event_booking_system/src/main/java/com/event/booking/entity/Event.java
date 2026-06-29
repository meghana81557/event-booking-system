package com.event.booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    private String description;

    @NotBlank
    private String location;

    @NotNull
    private LocalDateTime eventDate;

    private int totalSeats;

    private int availableSeats;

    private double price;

    private LocalDateTime createdAt = LocalDateTime.now();
}
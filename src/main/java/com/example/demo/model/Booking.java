package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Booking {
    private long bookingId;
    private String bookingTag;
    private String bookingDate;
    private String studentEmail;
    private int startHour;
    private int durationHours;

    @NotBlank(message="Field cannot be left blank");

    @Positive(message = "Invalid input");
}

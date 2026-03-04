package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {
    @PostMapping("/create-booking")
    public ResponseEntity<Booking> booking(@Valid @RequestBody Booking booking){
        Booking saved= BookingService.createBooking(booking);
        return ResponseEntity.status(HttpStatus.CREATED.body(saved);
    }

    @GetMapping("/all-bookings"){
        public ResponseEntity
    }
}

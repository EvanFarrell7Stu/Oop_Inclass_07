package com.example.demo.service;

import com.example.demo.model.Booking;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    public long nextId=1;


    public Booking createBooking(Booking booking){
        bookingId=nextId++;



    }

    public Booking updateBooking(Booking booking){}

    public getAllBookings(long id){}


}

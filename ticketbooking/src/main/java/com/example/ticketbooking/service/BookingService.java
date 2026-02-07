package com.example.ticketbooking.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ticketbooking.entity.Booking;
import com.example.ticketbooking.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Book ticket
    public Booking bookTicket(Booking booking) {
        return bookingRepository.save(booking);
    }
}


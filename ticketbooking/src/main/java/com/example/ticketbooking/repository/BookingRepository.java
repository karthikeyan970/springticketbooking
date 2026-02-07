package com.example.ticketbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ticketbooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
}

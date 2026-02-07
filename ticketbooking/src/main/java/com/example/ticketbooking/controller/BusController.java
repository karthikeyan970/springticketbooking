package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Bus;
import com.example.ticketbooking.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bus")
public class BusController {

    @Autowired
    private BusService busService;

    @GetMapping("/all")
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }

    @PostMapping("/add")
    public Bus addBus(@RequestBody Bus bus) {
        return busService.addBus(bus);
    }

    // Test mapping to verify controller loads
    @GetMapping("/")
    public String test() {
        return "BusController is working!";
    }
}

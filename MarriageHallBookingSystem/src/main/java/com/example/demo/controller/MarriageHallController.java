
package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.HallBookingDTO;
import com.example.demo.service.MarriageHallService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class MarriageHallController {

    private final MarriageHallService service;

    public MarriageHallController(MarriageHallService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<HallBookingDTO> addBooking(
            @Valid @RequestBody HallBookingDTO dto) {

        return new ResponseEntity<>(
                service.addBooking(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HallBookingDTO>> getAllBookings() {
        return ResponseEntity.ok(service.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HallBookingDTO> getBookingById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.getBookingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HallBookingDTO> updateBooking(
            @PathVariable Integer id,
            @Valid @RequestBody HallBookingDTO dto) {

        return ResponseEntity.ok(service.updateBooking(id, dto));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancelBooking(
            @PathVariable Integer id) {

        service.cancelBooking(id);
        return ResponseEntity.ok("Booking cancelled successfully");
    }

    @GetMapping("/report/date")
    public ResponseEntity<List<HallBookingDTO>> getBookingsBetweenDates(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {

        return ResponseEntity.ok(
                service.getBookingsBetweenDates(start, end));
    }

    @GetMapping("/report/capacity")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByCapacity(
            @RequestParam Integer minCapacity) {

        return ResponseEntity.ok(
                service.getBookingsByCapacity(minCapacity));
    }

    @GetMapping("/report/status")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByStatus(
            @RequestParam String status) {

        return ResponseEntity.ok(
                service.getBookingsByStatus(status));
    }
}


package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.HallBookingDTO;
import com.example.demo.service.MarriageHallService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class MarriageHallController {

    private final MarriageHallService marriageHallService;

    public MarriageHallController(MarriageHallService marriageHallService) {
        this.marriageHallService = marriageHallService;
    }

    @PostMapping
    public ResponseEntity<HallBookingDTO> addBooking(
            @Valid @RequestBody HallBookingDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(marriageHallService.addBooking(dto));
    }

    @GetMapping
    public ResponseEntity<List<HallBookingDTO>> getAllBookings() {

        return ResponseEntity.ok(marriageHallService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HallBookingDTO> getBookingById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(marriageHallService.getBookingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HallBookingDTO> updateBooking(
            @PathVariable Integer id,
            @Valid @RequestBody HallBookingDTO dto) {

        return ResponseEntity.ok(
                marriageHallService.updateBooking(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(
            @PathVariable Integer id) {

        marriageHallService.deleteBooking(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/report/date")
    public ResponseEntity<List<HallBookingDTO>> getBookingsBetweenDates(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return ResponseEntity.ok(
                marriageHallService.getBookingsBetweenDates(start, end));
    }

    @GetMapping("/report/capacity")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByCapacity(
            @RequestParam Integer minCapacity) {

        return ResponseEntity.ok(
                marriageHallService.getBookingsByCapacity(minCapacity));
    }

    @GetMapping("/report/status")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByStatus(
            @RequestParam String status) {

        return ResponseEntity.ok(
                marriageHallService.getBookingsByStatus(status));
    }
}

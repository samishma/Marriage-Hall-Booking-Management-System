
package com.example.demo.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.HallBookingDTO;
import com.example.demo.entity.MarriageHallBooking;
import com.example.demo.repository.MarriageHallRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class MarriageHallServiceImpl implements MarriageHallService {

    private final MarriageHallRepository repository;

    public MarriageHallServiceImpl(MarriageHallRepository repository) {
        this.repository = repository;
    }

    private void validateBooking(HallBookingDTO dto, Integer bookingId) {

        if (dto.getCustomerName() == null || dto.getCustomerName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (dto.getHallName() == null || dto.getHallName().isBlank()) {
            throw new IllegalArgumentException("Hall name is required");
        }

        if (dto.getEventDate() == null ||
                !dto.getEventDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Booking date must be a future date");
        }

        if (dto.getHallCapacity() == null || dto.getHallCapacity() <= 50) {
            throw new IllegalArgumentException("Hall capacity must be greater than 50");
        }

        if (dto.getRentAmount() == null ||
                dto.getRentAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Rent amount must be greater than 0");
        }

        if (dto.getBookingStatus() == null || dto.getBookingStatus().isBlank()) {
            throw new IllegalArgumentException("Booking status is required");
        }

        long count = repository.countConflictingBookings(
                dto.getHallName().trim(),
                dto.getEventDate(),
                bookingId);

        if (count > 0) {
            throw new IllegalArgumentException(
                    "This hall is already booked on the selected date");
        }
    }

    private MarriageHallBooking convertToEntity(HallBookingDTO dto) {

        MarriageHallBooking booking = new MarriageHallBooking();

        booking.setCustomerName(dto.getCustomerName().trim());
        booking.setHallName(dto.getHallName().trim());
        booking.setEventDate(dto.getEventDate());
        booking.setHallCapacity(dto.getHallCapacity());
        booking.setRentAmount(dto.getRentAmount());
        booking.setBookingStatus(dto.getBookingStatus().trim().toUpperCase());

        return booking;
    }

    private HallBookingDTO convertToDTO(MarriageHallBooking booking) {

        HallBookingDTO dto = new HallBookingDTO();

        dto.setBookingID(booking.getBookingID());
        dto.setCustomerName(booking.getCustomerName());
        dto.setHallName(booking.getHallName());
        dto.setEventDate(booking.getEventDate());
        dto.setHallCapacity(booking.getHallCapacity());
        dto.setRentAmount(booking.getRentAmount());
        dto.setBookingStatus(booking.getBookingStatus());

        return dto;
    }

    @Override
    public HallBookingDTO addBooking(HallBookingDTO dto) {

        validateBooking(dto, null);

        MarriageHallBooking booking = convertToEntity(dto);

        MarriageHallBooking savedBooking = repository.save(booking);

        return convertToDTO(savedBooking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getAllBookings() {

        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HallBookingDTO getBookingById(Integer id) {

        MarriageHallBooking booking = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Booking not found with ID: " + id));

        return convertToDTO(booking);
    }

    @Override
    public HallBookingDTO updateBooking(Integer id, HallBookingDTO dto) {

        MarriageHallBooking booking = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Booking not found with ID: " + id));

        if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
            throw new IllegalArgumentException(
                    "Cancelled bookings cannot be updated");
        }

        validateBooking(dto, id);

        booking.setCustomerName(dto.getCustomerName().trim());
        booking.setHallName(dto.getHallName().trim());
        booking.setEventDate(dto.getEventDate());
        booking.setHallCapacity(dto.getHallCapacity());
        booking.setRentAmount(dto.getRentAmount());
        booking.setBookingStatus(dto.getBookingStatus().trim().toUpperCase());

        return convertToDTO(repository.save(booking));
    }

    @Override

    public void deleteBooking(Integer id) {

        MarriageHallBooking booking = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Booking not found with ID: " + id));

        repository.delete(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getBookingsBetweenDates(
            LocalDate start, LocalDate end) {

        if (start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        return repository.findByEventDateBetween(start, end)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getBookingsByCapacity(Integer minCapacity) {

        if (minCapacity == null || minCapacity <= 50) {
            throw new IllegalArgumentException(
                    "Minimum capacity must be greater than 50");
        }

        return repository.findByHallCapacityGreaterThanEqual(minCapacity)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HallBookingDTO> getBookingsByStatus(String status) {

        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Booking status is required");
        }

        return repository.findByBookingStatusIgnoreCase(status.trim())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
}

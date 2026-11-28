
package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.dto.HallBookingDTO;

public interface MarriageHallService {

    HallBookingDTO addBooking(HallBookingDTO dto);

    List<HallBookingDTO> getAllBookings();

    HallBookingDTO getBookingById(Integer id);

    HallBookingDTO updateBooking(Integer id, HallBookingDTO dto);

    void cancelBooking(Integer id);

    List<HallBookingDTO> getBookingsBetweenDates(
            LocalDate start, LocalDate end);

    List<HallBookingDTO> getBookingsByCapacity(Integer minCapacity);

    List<HallBookingDTO> getBookingsByStatus(String status);
}

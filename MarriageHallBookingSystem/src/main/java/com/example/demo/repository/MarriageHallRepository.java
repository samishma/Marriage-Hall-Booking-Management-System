
package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.MarriageHallBooking;

public interface MarriageHallRepository extends JpaRepository<MarriageHallBooking, Integer> {

    List<MarriageHallBooking> findByEventDateBetween(
            LocalDate start, LocalDate end);

    List<MarriageHallBooking> findByHallCapacityGreaterThanEqual(
            Integer capacity);

    List<MarriageHallBooking> findByBookingStatusIgnoreCase(
            String status);

    @Query("SELECT COUNT(b) FROM MarriageHallBooking b " +
           "WHERE LOWER(b.hallName) = LOWER(:hallName) " +
           "AND b.eventDate = :eventDate " +
           "AND LOWER(b.bookingStatus) <> 'cancelled' " +
           "AND (:bookingId IS NULL OR b.bookingID <> :bookingId)")
    long countConflictingBookings(
            @Param("hallName") String hallName,
            @Param("eventDate") LocalDate eventDate,
            @Param("bookingId") Integer bookingId);
}

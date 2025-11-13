package com.jsp.FlightBookingSystem.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.FlightBookingSystem.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	
	 List<Booking> findByFlight_Id(Integer flightId);
	 
	 List<Booking> findByBookingDate(LocalDateTime date);
	 
	 List<Booking> findByStatus(String status);
	 
	 @Query("SELECT b FROM Booking b where b.flight.id = :id")
	 List<Booking> findByIdWithFlight(@Param("id") Integer id);
	 
}

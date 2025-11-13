package com.jsp.FlightBookingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.FlightBookingSystem.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer> {

	
	List<Passenger> findByContactNumber(Long contactNumber);
	
}

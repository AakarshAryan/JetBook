package com.jsp.FlightBookingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.FlightBookingSystem.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

	List<Payment> findByStatus(String status);
	
	List<Payment> findByAmountGreaterThan(Double amount);
	
	List<Payment> findByMode(String mode);

}

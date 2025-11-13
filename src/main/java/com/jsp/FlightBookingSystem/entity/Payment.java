package com.jsp.FlightBookingSystem.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Payment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	
	@OneToOne(mappedBy = "payment")
	@JsonIgnore
	private Booking booking;
	
	
	@CreationTimestamp
	private LocalDateTime paymentDate;
	
	private Double amount;
	private String mode;
	private String status;
}

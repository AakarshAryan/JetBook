package com.jsp.FlightBookingSystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Passenger {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "booking_id")
	private Booking booking;
	
	private String name;
	private Integer age;
	private String gender;
	@Column(unique = true)
	private String seatNumber;
	@Column(unique = true)
	private Long contactNumber;
}

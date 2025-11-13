package com.jsp.FlightBookingSystem.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Booking;
import com.jsp.FlightBookingSystem.service.BookingService;

@RequestMapping("/booking")
@RestController
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createdBooking(@RequestBody Booking booking){
		return bookingService.createBooking(booking);
	}
	
	@DeleteMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Booking>> deleteBooking(@PathVariable Integer id){
		return bookingService.deleteBooking(id);
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id){
		return bookingService.getBookingById(id);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings(){
		return bookingService.getAllBookings();
	}
	
	@GetMapping("/flightId/{flightId}")
	public ResponseEntity<ResponseStructure<List<Booking>>> findByFlightId(@PathVariable Integer flightId){
		return bookingService.findByFlightId(flightId);
	}
	
	@GetMapping("/bookingDate/{date}")
	public ResponseEntity<ResponseStructure<List<Booking>>> findByBookingDate(@PathVariable LocalDateTime date){
		return bookingService.findByBookingDate(date);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> findByStatus(@PathVariable String status){
		return bookingService.findByStatus(status);
	}
	
	@GetMapping("/paginationAndSorting/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Booking>>> getFlightByPaginationAndSorting(@PathVariable int pageNo, @PathVariable int pageSize, @PathVariable String field){
		return bookingService.getFlightByPaginationAndSorting(pageNo, pageSize, field);
	}
}

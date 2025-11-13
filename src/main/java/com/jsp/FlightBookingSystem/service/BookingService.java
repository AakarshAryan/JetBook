package com.jsp.FlightBookingSystem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.FlightBookingSystem.dao.BookingDao;
import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Booking;
import com.jsp.FlightBookingSystem.entity.Flight;
import com.jsp.FlightBookingSystem.entity.Payment;
import com.jsp.FlightBookingSystem.exception.IdNotFoundException;
import com.jsp.FlightBookingSystem.exception.MissingInformationException;
import com.jsp.FlightBookingSystem.exception.NoRecordAvailableException;
import com.jsp.FlightBookingSystem.exception.RecordAlreadyExixtsException;
import com.jsp.FlightBookingSystem.repository.FlightRepository;

@Service
public class BookingService {
	
	@Autowired
	private BookingDao bookingDao;
	
	@Autowired
	private FlightRepository flightRepository;
	
	@Transactional
	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		ResponseStructure<Booking> response = new ResponseStructure<>();

		if (booking.getFlight() == null || booking.getFlight().getId() == null) {
			throw new IdNotFoundException("Flight ID must be provided");
		}
		Flight flight = flightRepository.findById(booking.getFlight().getId()).orElseThrow(
				() -> new NoRecordAvailableException("Flight with ID: " + booking.getFlight().getId() + " not found"));

		booking.setFlight(flight);
		if (booking.getPassengers() == null || booking.getPassengers().isEmpty()) {
			throw new MissingInformationException("Passenger information must be provided");
		}
		booking.getPassengers().forEach(passenger -> passenger.setBooking(booking));
		int passengerCount = booking.getPassengers().size();
		int availableSeats = flight.getTotalSeats();
		if (passengerCount > availableSeats) {
			throw new MissingInformationException("The number of passengers  " + passengerCount + " exceeding available seats : "
					+ availableSeats + " in flight: " + flight.getAirline());
		}
		Double flightPrice = flight.getPrice();
		if (flightPrice == null) {
			throw new MissingInformationException("Flight price information is missing");
		}
		double totalAmount = flightPrice * passengerCount;
		flight.setTotalSeats(availableSeats - passengerCount);

		if (booking.getPayment() == null) {
			booking.setPayment(new Payment());
		}
		booking.getPayment().setAmount(totalAmount);
		Booking createdBooking = bookingDao.createBooking(booking);
		if (createdBooking != null && createdBooking.getId() != null) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("New Booking record created successfully");
			response.setData(createdBooking);
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			throw new RecordAlreadyExixtsException("Booking record could not be created");
		}
	}


	
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Integer id){
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		Optional<Booking> optionalBooking = bookingDao.getBookingById(id);
		
		if(optionalBooking.isPresent()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Booking record with ID: "+id+", is retrieved successfully");
			response.setData(optionalBooking.get());
			
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Booking record with ID: "+id+",, is not present");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings(){
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.getAllBookings();
		
		if(bookings.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("All "+bookings.size()+" Booking records retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("NO Booking record present");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Booking>>> findByFlightId(Integer id){
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.findByFlightId(id);
		
		if(bookings.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage(bookings.size()+" Booking record with Flight_id: "+id+", retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Booking record with Flight_id: "+id+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Booking>>> findByBookingDate(LocalDateTime date){
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.findByBookingDate(date);
		
		if(bookings.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage(bookings.size()+" Booking record with Booking Date: "+date+", retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("The Booking record with Booking Date: "+date+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Booking>>> findByStatus(String status){
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.findByStatus(status);
		
		if(bookings.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage(bookings.size()+" Booking record with Status: "+status+", retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("The Booking record with Status: "+status+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<Booking>> deleteBooking(Integer id){
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		Optional<Booking> optionalBooking = bookingDao.getBookingById(id);
		
		if(optionalBooking.isPresent()) {
			bookingDao.deleteBooking(optionalBooking.get());
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Booking record with ID: "+id+", is deleted successfully");
			response.setData(optionalBooking.get());
			
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Booking record with ID: "+id+",, is not present");
	}
	
	
	public ResponseEntity<ResponseStructure<Page<Booking>>> getFlightByPaginationAndSorting(int pageNo, int pageSize, String field){
		ResponseStructure<Page<Booking>> response= new ResponseStructure<Page<Booking>>();
		Page<Booking> bookings=bookingDao.getBookingByPaginationAndSorting(pageNo, pageSize, field);
		
		if(!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setData(bookings);
			response.setMessage("Booking records retieved after Pagination and Sorting, Page Number: "+pageNo+", Number of Records: "+pageSize+", Sorting based on: "+field);
			
			return new ResponseEntity<ResponseStructure<Page<Booking>>>(response,HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Booking records not found in the Page Number: "+pageNo);
	}

}

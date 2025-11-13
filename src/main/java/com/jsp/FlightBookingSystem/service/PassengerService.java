package com.jsp.FlightBookingSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.FlightBookingSystem.dao.PassengerDao;
import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Passenger;
import com.jsp.FlightBookingSystem.exception.IdNotFoundException;
import com.jsp.FlightBookingSystem.exception.NoRecordAvailableException;
import com.jsp.FlightBookingSystem.exception.RecordAlreadyExixtsException;

@Service
public class PassengerService {

	@Autowired
	private PassengerDao passengerDao;
	
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger){
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();

	    if(passenger.getId() != null) {
	        Optional<Passenger> optionalPassenger = passengerDao.getPassengerById(passenger.getId());
	        if(optionalPassenger.isPresent()) {
	            throw new RecordAlreadyExixtsException("The Passenger record with ID: "+passenger.getId()+", already exists");
	        }
	    }

	    Passenger addedPassenger = passengerDao.addPassenger(passenger);
	    response.setStatusCode(HttpStatus.CREATED.value());
	    response.setMessage("New Passenger record saved");
	    response.setData(addedPassenger);

	    return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengers(){
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> passengers = passengerDao.getAllPassenger();
		
		if(passengers.size()>0) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage(passengers.size()+" Passenger records retrieved successfully");
			response.setData(passengers);
			
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		}
		else
			throw new NoRecordAvailableException("No Passenger records available");
	}
	
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id){
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Optional<Passenger> optionalPassenger = passengerDao.getPassengerById(id);
		
		if(optionalPassenger.isPresent()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Passenger record with ID: "+id+", is retrieved successfully");
			response.setData(optionalPassenger.get());
			
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Passenger record with ID: "+id+", NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger){
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Optional<Passenger> optionalPassenger = passengerDao.updatePassenger(passenger.getId());
		
		if(optionalPassenger.isPresent()) {
			Passenger updatedPassenger = passengerDao.addPassenger(passenger);
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Passenger record with ID: "+passenger.getId()+", is UPDATED");
			response.setData(updatedPassenger);
			
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Passenger record with ID: "+passenger.getId()+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(Long contactNumber){
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> passengers = passengerDao.getPassengerByContactNumber(contactNumber);
		
		if(passengers.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Passenger record with Contact Number: "+contactNumber+", is retieved successfullly");
			response.setData(passengers);
			
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("The Passenger record with Contact Number: "+contactNumber+", is NOT available");
	}
	
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(int pageNo, int pageSize, String field){
		ResponseStructure<Page<Passenger>> response = new ResponseStructure<Page<Passenger>>();
		Page<Passenger> passengers = passengerDao.getPassengerByPaginationAndSorting(pageNo, pageSize, field);
		
		if(!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Passenger records retrieved after Pagination and Sorting, Page Number: "+(pageNo+1)+", Number of Records: "+pageSize+", Sorting based on: "+field);
			response.setData(passengers);
			
			return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Passenger records not found in the Page Number: "+pageNo);
	}
}

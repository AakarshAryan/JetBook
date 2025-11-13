package com.jsp.FlightBookingSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.FlightBookingSystem.dao.FlightDao;
import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Flight;
import com.jsp.FlightBookingSystem.exception.IdNotFoundException;
import com.jsp.FlightBookingSystem.exception.NoRecordAvailableException;
import com.jsp.FlightBookingSystem.exception.RecordAlreadyExixtsException;

@Service
public class FlightSservice {
	
	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight){
	    ResponseStructure<Flight> response = new ResponseStructure<Flight>();

	    if(flight.getId() != null) {
	        Optional<Flight> optionalFlight = flightDao.getFlightById(flight.getId());
	        if(optionalFlight.isPresent()) {
	            throw new RecordAlreadyExixtsException("Flight record with ID: " + flight.getId() + ", already exists");
	        }
	    }

	    Flight addedFlight = flightDao.addFlight(flight);
	    response.setStatusCode(HttpStatus.CREATED.value());
	    response.setMessage("New Flight record added");
	    response.setData(addedFlight);

	    return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.CREATED);
	}

		
	public ResponseEntity<ResponseStructure<Flight>> deleteFlight(Integer id){
		Optional<Flight> optionalFlight = flightDao.getFlightById(id);
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		
		if(optionalFlight.isPresent()) {
			flightDao.delete(optionalFlight.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("The Flight record with ID: "+id+", is DELETED");
			response.setData(optionalFlight.get());
			
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("The Flight record with ID: "+id+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(){
		List<Flight> allFlights = flightDao.getAllFlights();
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		
		if(allFlights.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("All "+allFlights.size()+" Flight records retrieved successfully");
			response.setData(allFlights);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("No Flight Record is present in the Database");
	}
	
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Integer id){
		Optional<Flight> optionalFlight = flightDao.getFlightById(id);
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		
		if(optionalFlight.isPresent()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Flight records with ID: "+id+", is retireved successfully");
			response.setData(optionalFlight.get());
			
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Flight records with ID: "+id+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight){
		Optional<Flight> optionalFlight = flightDao.getFlightById(flight.getId());
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		
		if(optionalFlight.isPresent()) {
			Flight updatedFlight = flightDao.addFlight(flight);
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Flight record with ID: "+flight.getId()+", is UPDATED successfully");
			response.setData(updatedFlight);
			
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("The Flight record with ID: "+flight.getId()+", is NOT FOUND");
	}	
	
	
	public ResponseEntity<ResponseStructure<List<Flight>>> findFlightsBySourceAndDestination(String source, String destination){
		List<Flight> flights = flightDao.findFlightsBySourceAndDestination(source, destination);
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		
		if(flights.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage(flights.size()+" Flight records with Source: "+source+" and Destination: "+destination+", retireved successfully");
			response.setData(flights);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Flight records with Source: "+source+" and Destination: "+destination+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Flight>>> findFlightsByAirline(String airline){
		List<Flight> flights = flightDao.findFlightsByAirline(airline);
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		
		if(flights.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage(flights.size()+" Flight records for Airline: "+airline+", retireved successfully");
			response.setData(flights);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Flight records of Airline: "+airline+", is NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightByPaginationAndSorting(int pageNo, int pageSize, String field){
		ResponseStructure<Page<Flight>> response= new ResponseStructure<Page<Flight>>();
		Page<Flight> flights=flightDao.getFlightsByPaginationAndSorting(pageNo, pageSize, field);
		
		if(!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setData(flights);
			response.setMessage("Flight records retieved after Pagination and Sorting, Page Number: "+(pageNo+1)+", Number of Records: "+pageSize+", Sorting based on: "+field);
			
			return new ResponseEntity<ResponseStructure<Page<Flight>>>(response,HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Flight records not found in the Page Number: "+pageNo);
	}
}

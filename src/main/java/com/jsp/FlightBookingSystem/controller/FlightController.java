package com.jsp.FlightBookingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Flight;
import com.jsp.FlightBookingSystem.service.FlightSservice;

@RequestMapping("/flight")
@RestController
public class FlightController {
	
	@Autowired
	private FlightSservice flightService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight){
		return flightService.addFlight(flight);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(){
		return flightService.getAllFlights();
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id){
		return flightService.getFlightById(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight){
		return flightService.updateFlight(flight);
	}
	
	@DeleteMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Flight>> deleteFlight(@PathVariable Integer id){
		return flightService.deleteFlight(id);
	}
	
	@GetMapping("/sourceAndDestination/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> findFlightsBySourceAndDestination(@PathVariable String source, @PathVariable String destination){
		return flightService.findFlightsBySourceAndDestination(source, destination);
	}
	
	@GetMapping("/airline/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> findFlightsByAirline(@PathVariable String airline){
		return flightService.findFlightsByAirline(airline);
	}
	
	@GetMapping("/paginationAndSorting/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightByPaginationAndSorting(@PathVariable int pageNo, @PathVariable int pageSize, @PathVariable String field){
		return flightService.getFlightByPaginationAndSorting(pageNo, pageSize, field);
	}
}

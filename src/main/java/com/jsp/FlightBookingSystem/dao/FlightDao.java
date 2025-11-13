package com.jsp.FlightBookingSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.FlightBookingSystem.entity.Flight;
import com.jsp.FlightBookingSystem.repository.FlightRepository;

@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	public Flight addFlight(Flight flight){
		return flightRepository.save(flight);
	}
	
	public List<Flight> getAllFlights(){
		return flightRepository.findAll();
	}
	
	public Optional<Flight> getFlightById(Integer id) {
		return flightRepository.findById(id);
	}
	
	public void delete(Flight flight) {
		flightRepository.delete(flight);
	}
	
	public List<Flight> findFlightsBySourceAndDestination(String source, String destination){
		return flightRepository.findBySourceAndDestination(source, destination);
	}
	
	public List<Flight> findFlightsByAirline(String airline){
		return flightRepository.findByAirline(airline);
	}
	
	public Page<Flight> getFlightsByPaginationAndSorting(int pageNo, int pageSize, String field){
		return flightRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(field).ascending()));
	}
}

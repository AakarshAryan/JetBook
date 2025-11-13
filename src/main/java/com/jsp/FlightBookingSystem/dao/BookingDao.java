package com.jsp.FlightBookingSystem.dao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.FlightBookingSystem.entity.Booking;
import com.jsp.FlightBookingSystem.repository.BookingRepository;

@Repository
public class BookingDao {
	
    @Autowired
    private BookingRepository bookingRepository;

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public Optional<Booking> getBookingById(Integer id) {
        return bookingRepository.findById(id);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> findByFlightId(Integer flightId) {
        return bookingRepository.findByIdWithFlight(flightId);
    }

    public List<Booking> findByBookingDate(LocalDateTime date) {
        return bookingRepository.findByBookingDate(date);
    }

    public List<Booking> findByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    public void deleteBooking(Booking booking) {
        bookingRepository.delete(booking);
    }

    public Page<Booking> getBookingByPaginationAndSorting(int pageNo, int pageSize, String field) {
        return bookingRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(field).ascending()));
    }
}


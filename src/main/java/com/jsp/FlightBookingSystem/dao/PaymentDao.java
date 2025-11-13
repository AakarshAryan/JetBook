package com.jsp.FlightBookingSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.FlightBookingSystem.entity.Payment;
import com.jsp.FlightBookingSystem.repository.PaymentRepository;

@Repository
public class PaymentDao {
	
	@Autowired
	private PaymentRepository paymentRepository;

	public Payment savePayment(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	public List<Payment> getAllPayment(){
		return paymentRepository.findAll();
	}
	
	public Optional<Payment> getPaymentById(Integer id){
		return paymentRepository.findById(id);
	}
	
	public List<Payment> getPaymentByStatus(String status){
		return paymentRepository.findByStatus(status);
	}
	
	public List<Payment> getPaymentByAmountGreaterThan(Double amount){
		return paymentRepository.findByAmountGreaterThan(amount);
	}
	
	public List<Payment> getPaymentByMode(String mode){
		return paymentRepository.findByMode(mode);
	}
	
	public Page<Payment> getPaymentByPaginationAndSorting(int pageNo, int pageSize, String field){
		return paymentRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(field).ascending()));
	}
}

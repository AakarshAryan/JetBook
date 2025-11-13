package com.jsp.FlightBookingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Payment;
import com.jsp.FlightBookingSystem.service.PaymentService;

@RequestMapping("/payment")
@RestController
public class PaymentController {

	@Autowired
	private PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment){
		return paymentService.savePayment(payment);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		return paymentService.getAllPayment();
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Integer id){
		return paymentService.getPaymentById(id);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable String status){
		return paymentService.getPaymentByStatus(status);
	}
	
	@GetMapping("/amountGreaterThan/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByAmountGreaterThan(@PathVariable Double amount){
		return paymentService.getPaymentByAmountGreaterThan(amount);
	}
	
	@GetMapping("/mode/{mode}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByMode(@PathVariable String mode){
		return paymentService.getPaymentByMode(mode);
	}
	
	@GetMapping("/paginationAndSorting/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPaginationAndSorting(@PathVariable int pageNo, @PathVariable int pageSize, @PathVariable String field){
		return paymentService.getPaymentByPaginationAndSorting(pageNo, pageSize, field);
	}
}

package com.jsp.FlightBookingSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.FlightBookingSystem.dao.PaymentDao;
import com.jsp.FlightBookingSystem.dto.ResponseStructure;
import com.jsp.FlightBookingSystem.entity.Payment;
import com.jsp.FlightBookingSystem.exception.IdNotFoundException;
import com.jsp.FlightBookingSystem.exception.NoRecordAvailableException;
import com.jsp.FlightBookingSystem.exception.RecordAlreadyExixtsException;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentDao paymentDao;
	
	public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment){
	    ResponseStructure<Payment> response = new ResponseStructure<Payment>();

	    if(payment.getId() != null) {
	        Optional<Payment> optionalPayment = paymentDao.getPaymentById(payment.getId());
	        if(optionalPayment.isPresent()) {
	            throw new RecordAlreadyExixtsException("The Payment record with ID: " + payment.getId() + ", already exists");
	        }
	    }

	    Payment savedPayment = paymentDao.savePayment(payment);
	    response.setStatusCode(HttpStatus.CREATED.value());
	    response.setMessage("New Payment record saved");
	    response.setData(savedPayment);

	    return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
	    ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
	    List<Payment> payments = paymentDao.getAllPayment();
	    
	    if(payments.size()>0) {
	    	response.setStatusCode(HttpStatus.FOUND.value());
		    response.setMessage("All "+payments.size()+" Payments Records are retireved successfully");
		    response.setData(payments);

		    return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.FOUND);
	    }
	    else
	    	throw new NoRecordAvailableException("Payment Records is empty");
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id){
		Optional<Payment> optionalPayment = paymentDao.getPaymentById(id);
	    ResponseStructure<Payment> response = new ResponseStructure<Payment>();

	    if(optionalPayment.isPresent()) {
	    	response.setStatusCode(HttpStatus.FOUND.value());
		    response.setMessage("The Payment record with ID: "+id+", is retireved successfully");
		    response.setData(optionalPayment.get());

		    return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.FOUND);
	    }
	    else
	    	throw new IdNotFoundException("The Payment record with ID: "+id+", NOT FOUND");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(String status){
		List<Payment> payments = paymentDao.getPaymentByStatus(status);
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		
		if(payments.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
		    response.setMessage(payments.size()+" Payment records with the Status: "+status+", retireved successfully");
		    response.setData(payments);

		    return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("The Payment record with status: "+status+", is not availabel");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByAmountGreaterThan(Double amount){
		List<Payment> payments = paymentDao.getPaymentByAmountGreaterThan(amount);
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		
		if(payments.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
		    response.setMessage(payments.size()+" Payment records with Amount Greater than: "+amount+", retireved successfully");
		    response.setData(payments);

		    return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("The Payment record with Amount greater than: "+amount+", is not availabel");
	}
	
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByMode(String mode){
		List<Payment> payments = paymentDao.getPaymentByMode(mode);
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		
		if(payments.size()>0) {
			response.setStatusCode(HttpStatus.FOUND.value());
		    response.setMessage(payments.size()+" Payment records with the Mode of transactions : "+mode+" retireved successfully");
		    response.setData(payments);

		    return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("The Payment record with the Mode of transaction: "+mode+", is not availabel");
	}
	
	
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPaginationAndSorting(int pageNo, int pageSize, String field){
		ResponseStructure<Page<Payment>> response = new ResponseStructure<Page<Payment>>();
		Page<Payment> payments = paymentDao.getPaymentByPaginationAndSorting(pageNo, pageSize, field);
		
		if(!payments.isEmpty()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Payment records retrieved after Pagination and Sorting, Page Number: "+(pageNo+1)+", Number of Records: "+pageSize+", Sorting based on: "+field);
			response.setData(payments);
			
			return new ResponseEntity<ResponseStructure<Page<Payment>>>(response, HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Payment records not found in the Page Number: "+pageNo);
	}
}

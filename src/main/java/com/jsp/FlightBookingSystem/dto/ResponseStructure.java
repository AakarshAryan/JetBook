package com.jsp.FlightBookingSystem.dto;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	
		private int StatusCode;
		private String message;
		private T Data;
}

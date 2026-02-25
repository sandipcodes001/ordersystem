package com.cashinvoice.ordersystem.exception;

public class OrderNotFoundException extends RuntimeException {
   
	
	public OrderNotFoundException(String message) {
        super(message);
    }
}
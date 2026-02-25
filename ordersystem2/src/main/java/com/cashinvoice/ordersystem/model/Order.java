package com.cashinvoice.ordersystem.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

	private String orderId;
	private String customerId;
	private String product;
	private double amount;
	private LocalDateTime createdAt;

}
package com.cashinvoice.ordersystem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.cashinvoice.ordersystem.dto.CreateOrderRequest;
import com.cashinvoice.ordersystem.exception.OrderNotFoundException;
import com.cashinvoice.ordersystem.model.Order;
import com.cashinvoice.ordersystem.repository.OrderRepository;
import com.cashinvoice.ordersystem.security.SecurityUtil;

@Service
public class OrderService {

    
    private final OrderRepository repository;
    private final OrderFileService fileService;

    public OrderService(OrderRepository repository,
                        OrderFileService fileService) {
        this.repository = repository;
        this.fileService = fileService;
    }
    public Order createOrder(CreateOrderRequest request) {

        String orderId = UUID.randomUUID().toString();
        LocalDateTime now = LocalDateTime.now();

        Order order = new Order(
                orderId,
                request.getCustomerId(),
                request.getProduct(),
                request.getAmount(),
                now
        );

        repository.save(order);
        
        // WRITE TO FILE 
        fileService.writeOrderToFile(order);
        
        return order;
    }

    public List<Order> getAllOrders() {
        return repository.getAllOrders();
    }
    public Order getOrderById(String orderId) {
    
    	    Order order = repository.findById(orderId)
    	            .orElseThrow(() -> new RuntimeException("Order not found"));

    	    String role = SecurityUtil.getLoggedInRole();
    	    String username = SecurityUtil.getLoggedInUsername();

    	    if (role.equals("ROLE_ADMIN")) {
    	        return order;
    	    }

    	    if (role.equals("ROLE_USER")) {
    	        if (!order.getCustomerId().equals(username)) {
    	            throw new RuntimeException("Access Denied");
    	        }
    	        return order;
    	    }

    	    throw new RuntimeException("Access Denied");
    	}

    public List<Order> getOrdersByCustomer(String customerId) {
        return repository.findByCustomerId(customerId);
    }
}
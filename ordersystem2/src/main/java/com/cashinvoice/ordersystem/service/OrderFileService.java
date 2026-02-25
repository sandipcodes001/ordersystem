package com.cashinvoice.ordersystem.service;

import com.cashinvoice.ordersystem.model.Order;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class OrderFileService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderFileService.class);

    private final ObjectMapper objectMapper;

    // Constructor Injection
    public OrderFileService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public void writeOrderToFile(Order order) {

        try {
            // Convert Order object to JSON string
            String json = objectMapper.writeValueAsString(order);

            // Ensure directory exists
            Path directoryPath = Paths.get("input/orders");
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
            }

            // Create file path
            Path filePath = directoryPath.resolve(
                    "order-" + order.getOrderId() + ".json"
            );

            // Write JSON to file
            Files.write(filePath, json.getBytes());

            logger.info("Order file created successfully: {}", filePath);

        } catch (IOException e) {
            logger.error("Error writing order file for OrderId={}",
                    order.getOrderId(), e);

            throw new RuntimeException("File writing failed", e);
        }
    }
}
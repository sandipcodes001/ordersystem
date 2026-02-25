package com.cashinvoice.ordersystem.route;

import com.cashinvoice.ordersystem.model.Order;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class FileToQueueRoute extends RouteBuilder {

    @Override
    public void configure() {

        // Global error handler
        onException(Exception.class)
                .handled(true)
                .log("Error processing file: ${exception.message}")
                .to("file:error/orders");

        from("file:input/orders?delete=true")
                .routeId("file-to-queue-route")

                .log("Reading file: ${file:name}")

                .unmarshal().json(Order.class)

                .process(exchange -> {
                    Order order = exchange.getMessage().getBody(Order.class);

                    if (order.getOrderId() == null ||
                        order.getCustomerId() == null ||
                        order.getAmount() <= 0) {
                        throw new IllegalArgumentException("Invalid Order");
                    }
                })

                .to("jms:queue:ORDER.CREATED.QUEUE")

                .log("Sent to queue: ${body.orderId}");
    }
}
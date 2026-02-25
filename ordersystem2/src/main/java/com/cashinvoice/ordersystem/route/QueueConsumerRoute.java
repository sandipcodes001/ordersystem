package com.cashinvoice.ordersystem.route;

import com.cashinvoice.ordersystem.model.Order;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class QueueConsumerRoute extends RouteBuilder {

    @Override
    public void configure() {

        from("jms:queue:ORDER.CREATED.QUEUE")
                .routeId("queue-consumer-route")

                .unmarshal().json(Order.class)

                .log("Order processed | OrderId=${body.orderId} "
                        + "| CustomerId=${body.customerId} "
                        + "| Amount=${body.amount}");
    }
}
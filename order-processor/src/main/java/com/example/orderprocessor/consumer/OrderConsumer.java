
package com.example.orderprocessor.consumer;

import com.example.orderprocessor.entity.Order;
import com.example.orderprocessor.service.OrderService;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    private final OrderService orderService;
    private final ObjectMapper objectMapper;

    public OrderConsumer(
            OrderService orderService,
            ObjectMapper objectMapper) {
        this.orderService = orderService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
        topics = "order-created",
        groupId = "order-group"
    )
    public void consume(String message) {

        try {
            System.out.println("Received Kafka message: " + message);

            Order order = objectMapper.readValue(
                message, Order.class
            );

            orderService.processOrder(order);

        } catch (Exception e) {
            System.err.println(
                "Error processing order: " + e.getMessage()
            );
        }
    }
}

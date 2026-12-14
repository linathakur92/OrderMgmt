
package com.example.orderservice.service;

import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "order-created";

    public OrderService(
            OrderRepository orderRepository,
            KafkaTemplate<String, String> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order createOrder(Order order) {

        order.setStatus("PENDING");

        Order savedOrder = orderRepository.save(order);

        String message = """
                {
                  "orderId": %d,
                  "customerId": %d,
                  "productName": "%s",
                  "quantity": %d,
                  "amount": %s,
                  "status": "%s"
                }
                """.formatted(
                savedOrder.getOrderId(),
                savedOrder.getCustomerId(),
                savedOrder.getProductName(),
                savedOrder.getQuantity(),
                savedOrder.getAmount().toPlainString(),
                savedOrder.getStatus()
        );

        kafkaTemplate.send(TOPIC, message);

        return savedOrder;
    }
}

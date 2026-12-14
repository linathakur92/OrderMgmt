
package com.example.orderprocessor.service;

import com.example.orderprocessor.entity.Order;
import com.example.orderprocessor.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void processOrder(Order order) {

        order.setStatus("PROCESSED");

        orderRepository.save(order);

        System.out.println(
            "Order processed successfully: " + order.getOrderId()
        );
    }
}

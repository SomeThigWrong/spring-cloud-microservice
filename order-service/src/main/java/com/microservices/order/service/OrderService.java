package com.microservices.order.service;

import com.microservices.order.entity.Order;
import com.microservices.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    public Order createOrder(Order order) {
        order.setCreatedDate(LocalDateTime.now());
        Order savedOrder = orderRepository.save(order);
        
        // Publish order created event
        kafkaTemplate.send("order-created", savedOrder);
        
        return savedOrder;
    }
    
    public Order updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            order.setOrderStatus(status);
            Order updatedOrder = orderRepository.save(order);
            
            // Publish order status updated event
            kafkaTemplate.send("order-status-updated", updatedOrder);
            
            return updatedOrder;
        }
        throw new RuntimeException("Order not found with id: " + orderId);
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public List<Order> getOrdersByPlantId(Long plantId) {
        return orderRepository.findByPlantId(plantId);
    }
    
    public List<Order> getOrdersBySupplierId(Long supplierId) {
        return orderRepository.findBySupplierId(supplierId);
    }
    
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByOrderStatus(status);
    }
    
    public void deleteOrder(Long id) {
        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            kafkaTemplate.send("order-deleted", id);
        } else {
            throw new RuntimeException("Order not found with id: " + id);
        }
    }
}

package com.microservices.order.saga;

import com.microservices.order.entity.Order;
import com.microservices.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderSagaManager {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    @KafkaListener(topics = "order-created", groupId = "saga-group")
    public void handleOrderCreated(Order order) {
        try {
            // Start saga for order processing
            SagaContext sagaContext = new SagaContext();
            sagaContext.setOrderId(order.getId());
            sagaContext.setStatus(SagaStatus.STARTED);
            
            // Publish event to create delivery
            kafkaTemplate.send("create-delivery", order);
            
            // Update saga status
            sagaContext.setStatus(SagaStatus.IN_PROGRESS);
            kafkaTemplate.send("saga-updated", sagaContext);
            
        } catch (Exception e) {
            // Compensate transaction
            compensateOrderCreation(order);
        }
    }
    
    @KafkaListener(topics = "delivery-created", groupId = "saga-group")
    public void handleDeliveryCreated(Object delivery) {
        try {
            // Update order status to confirmed
            // This would typically involve calling the order service
            // For now, we'll just log the success
            System.out.println("Delivery created successfully for order");
            
        } catch (Exception e) {
            // Compensate transaction
            compensateDeliveryCreation(delivery);
        }
    }
    
    @KafkaListener(topics = "delivery-failed", groupId = "saga-group")
    public void handleDeliveryFailed(Object delivery) {
        // Compensate the entire saga
        compensateOrderCreation(null);
    }
    
    private void compensateOrderCreation(Order order) {
        if (order != null) {
            // Cancel the order
            orderService.updateOrderStatus(order.getId(), Order.OrderStatus.CANCELLED);
            kafkaTemplate.send("order-cancelled", order);
        }
    }
    
    private void compensateDeliveryCreation(Object delivery) {
        // Cancel the delivery and update order status
        kafkaTemplate.send("cancel-delivery", delivery);
    }
    
    public enum SagaStatus {
        STARTED, IN_PROGRESS, COMPLETED, FAILED, COMPENSATED
    }
    
    public static class SagaContext {
        private Long orderId;
        private SagaStatus status;
        private String errorMessage;
        
        // Getters and setters
        public Long getOrderId() { return orderId; }
        public void setOrderId(Long orderId) { this.orderId = orderId; }
        
        public SagaStatus getStatus() { return status; }
        public void setStatus(SagaStatus status) { this.status = status; }
        
        public String getErrorMessage() { return errorMessage; }
        public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    }
}

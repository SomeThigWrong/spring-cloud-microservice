package com.microservices.email.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    @Autowired
    private JavaMailSender mailSender;
    
    @KafkaListener(topics = "order-created", groupId = "email-service-group")
    public void handleOrderCreated(Object orderData) {
        logger.info("Received order created event: {}", orderData);
        sendOrderConfirmationEmail(orderData);
    }
    
    @KafkaListener(topics = "delivery-confirmed", groupId = "email-service-group")
    public void handleDeliveryConfirmed(Object deliveryData) {
        logger.info("Received delivery confirmed event: {}", deliveryData);
        sendDeliveryConfirmationEmail(deliveryData);
    }
    
    @KafkaListener(topics = "return-goods-created", groupId = "email-service-group")
    public void handleReturnGoodsCreated(Object returnGoodsData) {
        logger.info("Received return goods created event: {}", returnGoodsData);
        sendReturnGoodsNotificationEmail(returnGoodsData);
    }
    
    @KafkaListener(topics = "complaint-created", groupId = "email-service-group")
    public void handleComplaintCreated(Object complaintData) {
        logger.info("Received complaint created event: {}", complaintData);
        sendComplaintNotificationEmail(complaintData);
    }
    
    public void sendOrderConfirmationEmail(Object orderData) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("restaurant@example.com");
            message.setSubject("Order Confirmation");
            message.setText("Your order has been created successfully. Order details: " + orderData);
            
            mailSender.send(message);
            logger.info("Order confirmation email sent successfully");
        } catch (Exception e) {
            logger.error("Failed to send order confirmation email", e);
        }
    }
    
    public void sendDeliveryConfirmationEmail(Object deliveryData) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("restaurant@example.com");
            message.setSubject("Delivery Confirmation");
            message.setText("Your delivery has been confirmed. Delivery details: " + deliveryData);
            
            mailSender.send(message);
            logger.info("Delivery confirmation email sent successfully");
        } catch (Exception e) {
            logger.error("Failed to send delivery confirmation email", e);
        }
    }
    
    public void sendReturnGoodsNotificationEmail(Object returnGoodsData) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("supplier@example.com");
            message.setSubject("Return Goods Notification");
            message.setText("A return goods request has been created. Details: " + returnGoodsData);
            
            mailSender.send(message);
            logger.info("Return goods notification email sent successfully");
        } catch (Exception e) {
            logger.error("Failed to send return goods notification email", e);
        }
    }
    
    public void sendComplaintNotificationEmail(Object complaintData) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("quality-assurance@example.com");
            message.setSubject("Complaint Notification");
            message.setText("A new complaint has been filed. Details: " + complaintData);
            
            mailSender.send(message);
            logger.info("Complaint notification email sent successfully");
        } catch (Exception e) {
            logger.error("Failed to send complaint notification email", e);
        }
    }
}


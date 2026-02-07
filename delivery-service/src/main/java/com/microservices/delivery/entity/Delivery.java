package com.microservices.delivery.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "deliveries")
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "plant_id")
    private Long plantId;
    
    @Column(name = "supplier_id")
    private Long supplierId;
    
    @Column(name = "plant_name")
    private String plantName;
    
    @Column(name = "supplier_name")
    private String supplierName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "order_type")
    private OrderType orderType;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_status")
    private DeliveryStatus deliveryStatus;
    
    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;
    
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    
    @OneToMany(mappedBy = "delivery", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeliveryDetail> deliveryDetails;
    
    // Constructors
    public Delivery() {}
    
    public Delivery(Long plantId, Long supplierId, String plantName, String supplierName, 
                   OrderType orderType, DeliveryStatus deliveryStatus, LocalDateTime deliveryDate) {
        this.plantId = plantId;
        this.supplierId = supplierId;
        this.plantName = plantName;
        this.supplierName = supplierName;
        this.orderType = orderType;
        this.deliveryStatus = deliveryStatus;
        this.deliveryDate = deliveryDate;
        this.createdDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getPlantId() { return plantId; }
    public void setPlantId(Long plantId) { this.plantId = plantId; }
    
    public Long getSupplierId() { return supplierId; }
    public void setSupplierId(Long supplierId) { this.supplierId = supplierId; }
    
    public String getPlantName() { return plantName; }
    public void setPlantName(String plantName) { this.plantName = plantName; }
    
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    
    public OrderType getOrderType() { return orderType; }
    public void setOrderType(OrderType orderType) { this.orderType = orderType; }
    
    public DeliveryStatus getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(DeliveryStatus deliveryStatus) { this.deliveryStatus = deliveryStatus; }
    
    public LocalDateTime getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(LocalDateTime deliveryDate) { this.deliveryDate = deliveryDate; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public List<DeliveryDetail> getDeliveryDetails() { return deliveryDetails; }
    public void setDeliveryDetails(List<DeliveryDetail> deliveryDetails) { this.deliveryDetails = deliveryDetails; }
    
    public enum OrderType {
        REGULAR, URGENT, BULK
    }
    
    public enum DeliveryStatus {
        PENDING, IN_TRANSIT, DELIVERED, FAILED, CANCELLED
    }
}

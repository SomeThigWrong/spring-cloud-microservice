package com.microservices.order.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_details")
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "order_id")
    private Long orderId;
    
    @Column(name = "material_id")
    private Long materialId;
    
    @Column(name = "material_name")
    private String materialName;
    
    @Column(name = "order_quantity")
    private Integer orderQuantity;
    
    @Column(name = "delivery_quantity")
    private Integer deliveryQuantity;
    
    @Column(name = "receiving_quantity")
    private Integer receivingQuantity;
    
    @Column(name = "order_unit")
    private String orderUnit;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", insertable = false, updatable = false)
    private Order order;
    
    // Constructors
    public OrderDetail() {}
    
    public OrderDetail(Long orderId, Long materialId, String materialName, 
                      Integer orderQuantity, String orderUnit) {
        this.orderId = orderId;
        this.materialId = materialId;
        this.materialName = materialName;
        this.orderQuantity = orderQuantity;
        this.orderUnit = orderUnit;
        this.deliveryQuantity = 0;
        this.receivingQuantity = 0;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public Long getMaterialId() { return materialId; }
    public void setMaterialId(Long materialId) { this.materialId = materialId; }
    
    public String getMaterialName() { return materialName; }
    public void setMaterialName(String materialName) { this.materialName = materialName; }
    
    public Integer getOrderQuantity() { return orderQuantity; }
    public void setOrderQuantity(Integer orderQuantity) { this.orderQuantity = orderQuantity; }
    
    public Integer getDeliveryQuantity() { return deliveryQuantity; }
    public void setDeliveryQuantity(Integer deliveryQuantity) { this.deliveryQuantity = deliveryQuantity; }
    
    public Integer getReceivingQuantity() { return receivingQuantity; }
    public void setReceivingQuantity(Integer receivingQuantity) { this.receivingQuantity = receivingQuantity; }
    
    public String getOrderUnit() { return orderUnit; }
    public void setOrderUnit(String orderUnit) { this.orderUnit = orderUnit; }
    
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
}

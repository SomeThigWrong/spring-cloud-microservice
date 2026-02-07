package com.microservices.delivery.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "delivery_details")
public class DeliveryDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "delivery_id")
    private Long deliveryId;
    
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
    @JoinColumn(name = "delivery_id", insertable = false, updatable = false)
    private Delivery delivery;
    
    // Constructors
    public DeliveryDetail() {}
    
    public DeliveryDetail(Long deliveryId, Long materialId, String materialName, 
                         Integer orderQuantity, Integer deliveryQuantity, String orderUnit) {
        this.deliveryId = deliveryId;
        this.materialId = materialId;
        this.materialName = materialName;
        this.orderQuantity = orderQuantity;
        this.deliveryQuantity = deliveryQuantity;
        this.orderUnit = orderUnit;
        this.receivingQuantity = 0;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getDeliveryId() { return deliveryId; }
    public void setDeliveryId(Long deliveryId) { this.deliveryId = deliveryId; }
    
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
    
    public Delivery getDelivery() { return delivery; }
    public void setDelivery(Delivery delivery) { this.delivery = delivery; }
}

package com.microservices.returngoods.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "return_goods_detail")
public class ReturnGoodsDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "return_goods_id")
    private Long returnGoodsId;

    @NotNull
    @Column(name = "material_id")
    private Long materialId;

    @NotBlank
    @Column(name = "material_name")
    private String materialName;

    @NotNull
    @Positive
    @Column(name = "return_quantity")
    private Double returnQuantity;

    @NotNull
    @Positive
    @Column(name = "delivery_quantity")
    private Double deliveryQuantity;

    @NotNull
    @Positive
    @Column(name = "receiving_quantity")
    private Double receivingQuantity;

    @NotBlank
    @Column(name = "order_unit")
    private String orderUnit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "return_goods_id", insertable = false, updatable = false)
    private ReturnGoods returnGoods;

    // Constructors
    public ReturnGoodsDetail() {}

    public ReturnGoodsDetail(Long returnGoodsId, Long materialId, String materialName, 
                            Double returnQuantity, Double deliveryQuantity, 
                            Double receivingQuantity, String orderUnit) {
        this.returnGoodsId = returnGoodsId;
        this.materialId = materialId;
        this.materialName = materialName;
        this.returnQuantity = returnQuantity;
        this.deliveryQuantity = deliveryQuantity;
        this.receivingQuantity = receivingQuantity;
        this.orderUnit = orderUnit;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getReturnGoodsId() {
        return returnGoodsId;
    }

    public void setReturnGoodsId(Long returnGoodsId) {
        this.returnGoodsId = returnGoodsId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public Double getReturnQuantity() {
        return returnQuantity;
    }

    public void setReturnQuantity(Double returnQuantity) {
        this.returnQuantity = returnQuantity;
    }

    public Double getDeliveryQuantity() {
        return deliveryQuantity;
    }

    public void setDeliveryQuantity(Double deliveryQuantity) {
        this.deliveryQuantity = deliveryQuantity;
    }

    public Double getReceivingQuantity() {
        return receivingQuantity;
    }

    public void setReceivingQuantity(Double receivingQuantity) {
        this.receivingQuantity = receivingQuantity;
    }

    public String getOrderUnit() {
        return orderUnit;
    }

    public void setOrderUnit(String orderUnit) {
        this.orderUnit = orderUnit;
    }

    public ReturnGoods getReturnGoods() {
        return returnGoods;
    }

    public void setReturnGoods(ReturnGoods returnGoods) {
        this.returnGoods = returnGoods;
    }
}


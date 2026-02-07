package com.microservices.returngoods.dto;

import com.microservices.returngoods.entity.ReturnGoods;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class ReturnGoodsResponse {
    private Long id;
    private Long plantId;
    private Long supplierId;
    private String plantName;
    private String supplierName;
    private LocalDateTime returnDate;
    private ReturnGoods.ReturnStatus returnStatus;
    private LocalDateTime createdDate;
    private List<ReturnGoodsDetailResponse> returnGoodsDetails;

    // Constructors
    public ReturnGoodsResponse() {}

    public ReturnGoodsResponse(ReturnGoods returnGoods) {
        this.id = returnGoods.getId();
        this.plantId = returnGoods.getPlantId();
        this.supplierId = returnGoods.getSupplierId();
        this.plantName = returnGoods.getPlantName();
        this.supplierName = returnGoods.getSupplierName();
        this.returnDate = returnGoods.getReturnDate();
        this.returnStatus = returnGoods.getReturnStatus();
        this.createdDate = returnGoods.getCreatedDate();
        this.returnGoodsDetails = returnGoods.getReturnGoodsDetails() != null ?
            returnGoods.getReturnGoodsDetails().stream()
                .map(ReturnGoodsDetailResponse::new)
                .collect(Collectors.toList()) : null;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlantId() {
        return plantId;
    }

    public void setPlantId(Long plantId) {
        this.plantId = plantId;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public String getPlantName() {
        return plantName;
    }

    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public ReturnGoods.ReturnStatus getReturnStatus() {
        return returnStatus;
    }

    public void setReturnStatus(ReturnGoods.ReturnStatus returnStatus) {
        this.returnStatus = returnStatus;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public List<ReturnGoodsDetailResponse> getReturnGoodsDetails() {
        return returnGoodsDetails;
    }

    public void setReturnGoodsDetails(List<ReturnGoodsDetailResponse> returnGoodsDetails) {
        this.returnGoodsDetails = returnGoodsDetails;
    }

    public static class ReturnGoodsDetailResponse {
        private Long id;
        private Long returnGoodsId;
        private Long materialId;
        private String materialName;
        private Double returnQuantity;
        private Double deliveryQuantity;
        private Double receivingQuantity;
        private String orderUnit;

        // Constructors
        public ReturnGoodsDetailResponse() {}

        public ReturnGoodsDetailResponse(com.microservices.returngoods.entity.ReturnGoodsDetail detail) {
            this.id = detail.getId();
            this.returnGoodsId = detail.getReturnGoodsId();
            this.materialId = detail.getMaterialId();
            this.materialName = detail.getMaterialName();
            this.returnQuantity = detail.getReturnQuantity();
            this.deliveryQuantity = detail.getDeliveryQuantity();
            this.receivingQuantity = detail.getReceivingQuantity();
            this.orderUnit = detail.getOrderUnit();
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
    }
}


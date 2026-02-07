package com.microservices.returngoods.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;
import java.util.List;

public class ReturnGoodsRequest {
    @NotNull
    private Long plantId;

    @NotNull
    private Long supplierId;

    @NotBlank
    private String plantName;

    @NotBlank
    private String supplierName;

    @NotNull
    private LocalDateTime returnDate;

    @Valid
    @NotNull
    private List<ReturnGoodsDetailRequest> returnGoodsDetails;

    // Constructors
    public ReturnGoodsRequest() {}

    public ReturnGoodsRequest(Long plantId, Long supplierId, String plantName, String supplierName, 
                             LocalDateTime returnDate, List<ReturnGoodsDetailRequest> returnGoodsDetails) {
        this.plantId = plantId;
        this.supplierId = supplierId;
        this.plantName = plantName;
        this.supplierName = supplierName;
        this.returnDate = returnDate;
        this.returnGoodsDetails = returnGoodsDetails;
    }

    // Getters and Setters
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

    public List<ReturnGoodsDetailRequest> getReturnGoodsDetails() {
        return returnGoodsDetails;
    }

    public void setReturnGoodsDetails(List<ReturnGoodsDetailRequest> returnGoodsDetails) {
        this.returnGoodsDetails = returnGoodsDetails;
    }

    public static class ReturnGoodsDetailRequest {
        @NotNull
        private Long materialId;

        @NotBlank
        private String materialName;

        @NotNull
        @Positive
        private Double returnQuantity;

        @NotNull
        @Positive
        private Double deliveryQuantity;

        @NotNull
        @Positive
        private Double receivingQuantity;

        @NotBlank
        private String orderUnit;

        // Constructors
        public ReturnGoodsDetailRequest() {}

        public ReturnGoodsDetailRequest(Long materialId, String materialName, Double returnQuantity, 
                                       Double deliveryQuantity, Double receivingQuantity, String orderUnit) {
            this.materialId = materialId;
            this.materialName = materialName;
            this.returnQuantity = returnQuantity;
            this.deliveryQuantity = deliveryQuantity;
            this.receivingQuantity = receivingQuantity;
            this.orderUnit = orderUnit;
        }

        // Getters and Setters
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


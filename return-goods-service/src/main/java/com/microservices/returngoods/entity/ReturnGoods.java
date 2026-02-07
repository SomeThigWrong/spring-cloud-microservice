package com.microservices.returngoods.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "return_goods")
public class ReturnGoods {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "plant_id")
    private Long plantId;

    @NotNull
    @Column(name = "supplier_id")
    private Long supplierId;

    @NotBlank
    @Column(name = "plant_name")
    private String plantName;

    @NotBlank
    @Column(name = "supplier_name")
    private String supplierName;

    @NotNull
    @Column(name = "return_date")
    private LocalDateTime returnDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "return_status")
    private ReturnStatus returnStatus;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @OneToMany(mappedBy = "returnGoods", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ReturnGoodsDetail> returnGoodsDetails;

    public enum ReturnStatus {
        PENDING, CONFIRMED, REJECTED, COMPLETED
    }

    // Constructors
    public ReturnGoods() {}

    public ReturnGoods(Long plantId, Long supplierId, String plantName, String supplierName, 
                      LocalDateTime returnDate, ReturnStatus returnStatus) {
        this.plantId = plantId;
        this.supplierId = supplierId;
        this.plantName = plantName;
        this.supplierName = supplierName;
        this.returnDate = returnDate;
        this.returnStatus = returnStatus;
        this.createdDate = LocalDateTime.now();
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

    public ReturnStatus getReturnStatus() {
        return returnStatus;
    }

    public void setReturnStatus(ReturnStatus returnStatus) {
        this.returnStatus = returnStatus;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public List<ReturnGoodsDetail> getReturnGoodsDetails() {
        return returnGoodsDetails;
    }

    public void setReturnGoodsDetails(List<ReturnGoodsDetail> returnGoodsDetails) {
        this.returnGoodsDetails = returnGoodsDetails;
    }
}


package com.microservices.complaint.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "complaint")
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "delivery_id")
    private Long deliveryId;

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

    @Enumerated(EnumType.STRING)
    @Column(name = "complaint_status")
    private ComplaintStatus complaintStatus;

    @NotNull
    @Column(name = "complaint_date")
    private LocalDateTime complaintDate;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @OneToMany(mappedBy = "complaint", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ComplaintDetail> complaintDetails;

    public enum ComplaintStatus {
        PENDING, UNDER_REVIEW, RESOLVED, REJECTED, ESCALATED
    }

    // Constructors
    public Complaint() {}

    public Complaint(Long deliveryId, Long plantId, Long supplierId, String plantName, 
                    String supplierName, ComplaintStatus complaintStatus, LocalDateTime complaintDate) {
        this.deliveryId = deliveryId;
        this.plantId = plantId;
        this.supplierId = supplierId;
        this.plantName = plantName;
        this.supplierName = supplierName;
        this.complaintStatus = complaintStatus;
        this.complaintDate = complaintDate;
        this.createdDate = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId) {
        this.deliveryId = deliveryId;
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

    public ComplaintStatus getComplaintStatus() {
        return complaintStatus;
    }

    public void setComplaintStatus(ComplaintStatus complaintStatus) {
        this.complaintStatus = complaintStatus;
    }

    public LocalDateTime getComplaintDate() {
        return complaintDate;
    }

    public void setComplaintDate(LocalDateTime complaintDate) {
        this.complaintDate = complaintDate;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public List<ComplaintDetail> getComplaintDetails() {
        return complaintDetails;
    }

    public void setComplaintDetails(List<ComplaintDetail> complaintDetails) {
        this.complaintDetails = complaintDetails;
    }
}


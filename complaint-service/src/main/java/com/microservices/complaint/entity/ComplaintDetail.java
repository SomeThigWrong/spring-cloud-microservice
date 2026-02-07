package com.microservices.complaint.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "complaint_detail")
public class ComplaintDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "complaint_id")
    private Long complaintId;

    @NotNull
    @Column(name = "material_id")
    private Long materialId;

    @NotBlank
    @Column(name = "material_name")
    private String materialName;

    @NotNull
    @Positive
    @Column(name = "complaint_quantity")
    private Double complaintQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "complaint_status_item")
    private ComplaintStatusItem complaintStatusItem;

    @NotNull
    @Positive
    @Column(name = "order_quantity")
    private Double orderQuantity;

    @NotNull
    @Positive
    @Column(name = "delivery_quantity")
    private Double deliveryQuantity;

    @NotNull
    @Positive
    @Column(name = "receiving_quantity")
    private Double receivingQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "error_type")
    private ErrorType errorType;

    @Column(name = "error_reason")
    private String errorReason;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type")
    private ActionType actionType;

    @Column(name = "action")
    private String action;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "complaint_id", insertable = false, updatable = false)
    private Complaint complaint;

    public enum ComplaintStatusItem {
        PENDING, UNDER_REVIEW, RESOLVED, REJECTED
    }

    public enum ErrorType {
        QUALITY_ISSUE, QUANTITY_MISMATCH, DAMAGED_GOODS, WRONG_ITEM, EXPIRED_ITEM, OTHER
    }

    public enum ActionType {
        REPLACE, REFUND, CREDIT, INVESTIGATE, ESCALATE, CLOSE
    }

    // Constructors
    public ComplaintDetail() {}

    public ComplaintDetail(Long complaintId, Long materialId, String materialName, 
                          Double complaintQuantity, ComplaintStatusItem complaintStatusItem,
                          Double orderQuantity, Double deliveryQuantity, Double receivingQuantity,
                          ErrorType errorType, String errorReason, ActionType actionType, String action) {
        this.complaintId = complaintId;
        this.materialId = materialId;
        this.materialName = materialName;
        this.complaintQuantity = complaintQuantity;
        this.complaintStatusItem = complaintStatusItem;
        this.orderQuantity = orderQuantity;
        this.deliveryQuantity = deliveryQuantity;
        this.receivingQuantity = receivingQuantity;
        this.errorType = errorType;
        this.errorReason = errorReason;
        this.actionType = actionType;
        this.action = action;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(Long complaintId) {
        this.complaintId = complaintId;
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

    public Double getComplaintQuantity() {
        return complaintQuantity;
    }

    public void setComplaintQuantity(Double complaintQuantity) {
        this.complaintQuantity = complaintQuantity;
    }

    public ComplaintStatusItem getComplaintStatusItem() {
        return complaintStatusItem;
    }

    public void setComplaintStatusItem(ComplaintStatusItem complaintStatusItem) {
        this.complaintStatusItem = complaintStatusItem;
    }

    public Double getOrderQuantity() {
        return orderQuantity;
    }

    public void setOrderQuantity(Double orderQuantity) {
        this.orderQuantity = orderQuantity;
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

    public ErrorType getErrorType() {
        return errorType;
    }

    public void setErrorType(ErrorType errorType) {
        this.errorType = errorType;
    }

    public String getErrorReason() {
        return errorReason;
    }

    public void setErrorReason(String errorReason) {
        this.errorReason = errorReason;
    }

    public ActionType getActionType() {
        return actionType;
    }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Complaint getComplaint() {
        return complaint;
    }

    public void setComplaint(Complaint complaint) {
        this.complaint = complaint;
    }
}


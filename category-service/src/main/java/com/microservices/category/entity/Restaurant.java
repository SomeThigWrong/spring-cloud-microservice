package com.microservices.category.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "restaurants")
public class Restaurant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long plantId;
    
    @NotBlank(message = "Plant code is required")
    @Size(max = 50, message = "Plant code must not exceed 50 characters")
    @Column(name = "plant_code", unique = true, nullable = false)
    private String plantCode;
    
    @NotBlank(message = "Plant name is required")
    @Size(max = 255, message = "Plant name must not exceed 255 characters")
    @Column(name = "plant_name", nullable = false)
    private String plantName;
    
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;
    
    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
    }
    
    // Constructors
    public Restaurant() {}
    
    public Restaurant(String plantCode, String plantName) {
        this.plantCode = plantCode;
        this.plantName = plantName;
    }
    
    // Getters and Setters
    public Long getPlantId() {
        return plantId;
    }
    
    public void setPlantId(Long plantId) {
        this.plantId = plantId;
    }
    
    public String getPlantCode() {
        return plantCode;
    }
    
    public void setPlantCode(String plantCode) {
        this.plantCode = plantCode;
    }
    
    public String getPlantName() {
        return plantName;
    }
    
    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}



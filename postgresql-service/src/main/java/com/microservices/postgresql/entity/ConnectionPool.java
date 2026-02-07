package com.microservices.postgresql.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "connection_pools")
public class ConnectionPool {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "pool_name")
    private String poolName;
    
    @Column(name = "database_id")
    private Long databaseId;
    
    @Column(name = "min_connections")
    private Integer minConnections;
    
    @Column(name = "max_connections")
    private Integer maxConnections;
    
    @Column(name = "current_connections")
    private Integer currentConnections;
    
    @Column(name = "active_connections")
    private Integer activeConnections;
    
    @Column(name = "idle_connections")
    private Integer idleConnections;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
    
    // Constructors
    public ConnectionPool() {}
    
    public ConnectionPool(String poolName, Long databaseId, Integer minConnections, Integer maxConnections) {
        this.poolName = poolName;
        this.databaseId = databaseId;
        this.minConnections = minConnections;
        this.maxConnections = maxConnections;
        this.currentConnections = 0;
        this.activeConnections = 0;
        this.idleConnections = 0;
        this.status = "ACTIVE";
        this.createdDate = LocalDateTime.now();
        this.lastUpdated = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getPoolName() { return poolName; }
    public void setPoolName(String poolName) { this.poolName = poolName; }
    
    public Long getDatabaseId() { return databaseId; }
    public void setDatabaseId(Long databaseId) { this.databaseId = databaseId; }
    
    public Integer getMinConnections() { return minConnections; }
    public void setMinConnections(Integer minConnections) { this.minConnections = minConnections; }
    
    public Integer getMaxConnections() { return maxConnections; }
    public void setMaxConnections(Integer maxConnections) { this.maxConnections = maxConnections; }
    
    public Integer getCurrentConnections() { return currentConnections; }
    public void setCurrentConnections(Integer currentConnections) { this.currentConnections = currentConnections; }
    
    public Integer getActiveConnections() { return activeConnections; }
    public void setActiveConnections(Integer activeConnections) { this.activeConnections = activeConnections; }
    
    public Integer getIdleConnections() { return idleConnections; }
    public void setIdleConnections(Integer idleConnections) { this.idleConnections = idleConnections; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}

package com.microservices.postgresql.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "database_info")
public class DatabaseInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "database_name")
    private String databaseName;
    
    @Column(name = "host")
    private String host;
    
    @Column(name = "port")
    private Integer port;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "version")
    private String version;
    
    @Column(name = "max_connections")
    private Integer maxConnections;
    
    @Column(name = "current_connections")
    private Integer currentConnections;
    
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
    
    // Constructors
    public DatabaseInfo() {}
    
    public DatabaseInfo(String databaseName, String host, Integer port, String status, String version) {
        this.databaseName = databaseName;
        this.host = host;
        this.port = port;
        this.status = status;
        this.version = version;
        this.createdDate = LocalDateTime.now();
        this.lastUpdated = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getDatabaseName() { return databaseName; }
    public void setDatabaseName(String databaseName) { this.databaseName = databaseName; }
    
    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }
    
    public Integer getPort() { return port; }
    public void setPort(Integer port) { this.port = port; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public Integer getMaxConnections() { return maxConnections; }
    public void setMaxConnections(Integer maxConnections) { this.maxConnections = maxConnections; }
    
    public Integer getCurrentConnections() { return currentConnections; }
    public void setCurrentConnections(Integer currentConnections) { this.currentConnections = currentConnections; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}

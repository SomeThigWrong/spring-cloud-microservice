package com.microservices.postgresql.service;

import com.microservices.postgresql.entity.ConnectionPool;
import com.microservices.postgresql.entity.DatabaseInfo;
import com.microservices.postgresql.repository.ConnectionPoolRepository;
import com.microservices.postgresql.repository.DatabaseInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PostgreSQLService {
    
    @Autowired
    private DatabaseInfoRepository databaseInfoRepository;
    
    @Autowired
    private ConnectionPoolRepository connectionPoolRepository;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    public DatabaseInfo createDatabase(DatabaseInfo databaseInfo) {
        databaseInfo.setCreatedDate(LocalDateTime.now());
        databaseInfo.setLastUpdated(LocalDateTime.now());
        DatabaseInfo savedDatabase = databaseInfoRepository.save(databaseInfo);
        
        // Publish database created event
        kafkaTemplate.send("database-created", savedDatabase);
        
        return savedDatabase;
    }
    
    public ConnectionPool createConnectionPool(ConnectionPool connectionPool) {
        connectionPool.setCreatedDate(LocalDateTime.now());
        connectionPool.setLastUpdated(LocalDateTime.now());
        ConnectionPool savedPool = connectionPoolRepository.save(connectionPool);
        
        // Publish connection pool created event
        kafkaTemplate.send("connection-pool-created", savedPool);
        
        return savedPool;
    }
    
    public DatabaseInfo getDatabaseById(Long id) {
        return databaseInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Database not found with id: " + id));
    }
    
    public List<DatabaseInfo> getAllDatabases() {
        return databaseInfoRepository.findAll();
    }
    
    public List<DatabaseInfo> getActiveDatabases() {
        return databaseInfoRepository.findByStatus("ACTIVE");
    }
    
    public ConnectionPool getConnectionPoolById(Long id) {
        return connectionPoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Connection pool not found with id: " + id));
    }
    
    public List<ConnectionPool> getAllConnectionPools() {
        return connectionPoolRepository.findAll();
    }
    
    public List<ConnectionPool> getConnectionPoolsByDatabaseId(Long databaseId) {
        return connectionPoolRepository.findByDatabaseId(databaseId);
    }
    
    public DatabaseInfo updateDatabaseStatus(Long id, String status) {
        Optional<DatabaseInfo> databaseOpt = databaseInfoRepository.findById(id);
        if (databaseOpt.isPresent()) {
            DatabaseInfo database = databaseOpt.get();
            database.setStatus(status);
            database.setLastUpdated(LocalDateTime.now());
            DatabaseInfo updatedDatabase = databaseInfoRepository.save(database);
            
            // Publish database status updated event
            kafkaTemplate.send("database-status-updated", updatedDatabase);
            
            return updatedDatabase;
        }
        throw new RuntimeException("Database not found with id: " + id);
    }
    
    public ConnectionPool updateConnectionPoolStatus(Long id, String status) {
        Optional<ConnectionPool> poolOpt = connectionPoolRepository.findById(id);
        if (poolOpt.isPresent()) {
            ConnectionPool pool = poolOpt.get();
            pool.setStatus(status);
            pool.setLastUpdated(LocalDateTime.now());
            ConnectionPool updatedPool = connectionPoolRepository.save(pool);
            
            // Publish connection pool status updated event
            kafkaTemplate.send("connection-pool-status-updated", updatedPool);
            
            return updatedPool;
        }
        throw new RuntimeException("Connection pool not found with id: " + id);
    }
    
    public boolean testDatabaseConnection(String host, Integer port, String databaseName, String username, String password) {
        try {
            String url = String.format("jdbc:postgresql://%s:%d/%s", host, port, databaseName);
            Connection connection = DriverManager.getConnection(url, username, password);
            connection.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }
    
    @Scheduled(fixedRate = 30000) // Every 30 seconds
    public void monitorDatabaseConnections() {
        List<DatabaseInfo> databases = databaseInfoRepository.findAll();
        for (DatabaseInfo database : databases) {
            // Simulate connection monitoring
            int currentConnections = (int) (Math.random() * database.getMaxConnections());
            database.setCurrentConnections(currentConnections);
            database.setLastUpdated(LocalDateTime.now());
            databaseInfoRepository.save(database);
            
            // Check for high connection usage
            if (currentConnections > database.getMaxConnections() * 0.8) {
                kafkaTemplate.send("database-high-usage", database);
            }
        }
    }
    
    @Scheduled(fixedRate = 60000) // Every minute
    public void monitorConnectionPools() {
        List<ConnectionPool> pools = connectionPoolRepository.findAll();
        for (ConnectionPool pool : pools) {
            // Simulate pool monitoring
            int currentConnections = (int) (Math.random() * pool.getMaxConnections());
            int activeConnections = (int) (currentConnections * 0.7);
            int idleConnections = currentConnections - activeConnections;
            
            pool.setCurrentConnections(currentConnections);
            pool.setActiveConnections(activeConnections);
            pool.setIdleConnections(idleConnections);
            pool.setLastUpdated(LocalDateTime.now());
            connectionPoolRepository.save(pool);
            
            // Check for high pool usage
            if (currentConnections > pool.getMaxConnections() * 0.9) {
                kafkaTemplate.send("connection-pool-high-usage", pool);
            }
        }
    }
    
    public void deleteDatabase(Long id) {
        if (databaseInfoRepository.existsById(id)) {
            databaseInfoRepository.deleteById(id);
            kafkaTemplate.send("database-deleted", id);
        } else {
            throw new RuntimeException("Database not found with id: " + id);
        }
    }
    
    public void deleteConnectionPool(Long id) {
        if (connectionPoolRepository.existsById(id)) {
            connectionPoolRepository.deleteById(id);
            kafkaTemplate.send("connection-pool-deleted", id);
        } else {
            throw new RuntimeException("Connection pool not found with id: " + id);
        }
    }
}

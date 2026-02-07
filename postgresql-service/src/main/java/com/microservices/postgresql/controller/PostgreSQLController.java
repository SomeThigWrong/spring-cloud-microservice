package com.microservices.postgresql.controller;

import com.microservices.postgresql.entity.ConnectionPool;
import com.microservices.postgresql.entity.DatabaseInfo;
import com.microservices.postgresql.service.PostgreSQLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/postgresql")
@CrossOrigin(origins = "*")
public class PostgreSQLController {
    
    @Autowired
    private PostgreSQLService postgreSQLService;
    
    // Database Management Endpoints
    @PostMapping("/databases")
    public ResponseEntity<DatabaseInfo> createDatabase(@RequestBody DatabaseInfo databaseInfo) {
        DatabaseInfo createdDatabase = postgreSQLService.createDatabase(databaseInfo);
        return ResponseEntity.ok(createdDatabase);
    }
    
    @GetMapping("/databases/{id}")
    public ResponseEntity<DatabaseInfo> getDatabaseById(@PathVariable Long id) {
        DatabaseInfo database = postgreSQLService.getDatabaseById(id);
        return ResponseEntity.ok(database);
    }
    
    @GetMapping("/databases")
    public ResponseEntity<List<DatabaseInfo>> getAllDatabases() {
        List<DatabaseInfo> databases = postgreSQLService.getAllDatabases();
        return ResponseEntity.ok(databases);
    }
    
    @GetMapping("/databases/active")
    public ResponseEntity<List<DatabaseInfo>> getActiveDatabases() {
        List<DatabaseInfo> databases = postgreSQLService.getActiveDatabases();
        return ResponseEntity.ok(databases);
    }
    
    @PutMapping("/databases/{id}/status")
    public ResponseEntity<DatabaseInfo> updateDatabaseStatus(@PathVariable Long id, 
                                                           @RequestParam String status) {
        DatabaseInfo updatedDatabase = postgreSQLService.updateDatabaseStatus(id, status);
        return ResponseEntity.ok(updatedDatabase);
    }
    
    @DeleteMapping("/databases/{id}")
    public ResponseEntity<Void> deleteDatabase(@PathVariable Long id) {
        postgreSQLService.deleteDatabase(id);
        return ResponseEntity.ok().build();
    }
    
    // Connection Pool Management Endpoints
    @PostMapping("/connection-pools")
    public ResponseEntity<ConnectionPool> createConnectionPool(@RequestBody ConnectionPool connectionPool) {
        ConnectionPool createdPool = postgreSQLService.createConnectionPool(connectionPool);
        return ResponseEntity.ok(createdPool);
    }
    
    @GetMapping("/connection-pools/{id}")
    public ResponseEntity<ConnectionPool> getConnectionPoolById(@PathVariable Long id) {
        ConnectionPool pool = postgreSQLService.getConnectionPoolById(id);
        return ResponseEntity.ok(pool);
    }
    
    @GetMapping("/connection-pools")
    public ResponseEntity<List<ConnectionPool>> getAllConnectionPools() {
        List<ConnectionPool> pools = postgreSQLService.getAllConnectionPools();
        return ResponseEntity.ok(pools);
    }
    
    @GetMapping("/connection-pools/database/{databaseId}")
    public ResponseEntity<List<ConnectionPool>> getConnectionPoolsByDatabaseId(@PathVariable Long databaseId) {
        List<ConnectionPool> pools = postgreSQLService.getConnectionPoolsByDatabaseId(databaseId);
        return ResponseEntity.ok(pools);
    }
    
    @PutMapping("/connection-pools/{id}/status")
    public ResponseEntity<ConnectionPool> updateConnectionPoolStatus(@PathVariable Long id, 
                                                                   @RequestParam String status) {
        ConnectionPool updatedPool = postgreSQLService.updateConnectionPoolStatus(id, status);
        return ResponseEntity.ok(updatedPool);
    }
    
    @DeleteMapping("/connection-pools/{id}")
    public ResponseEntity<Void> deleteConnectionPool(@PathVariable Long id) {
        postgreSQLService.deleteConnectionPool(id);
        return ResponseEntity.ok().build();
    }
    
    // Database Connection Testing
    @PostMapping("/test-connection")
    public ResponseEntity<Boolean> testDatabaseConnection(@RequestParam String host,
                                                         @RequestParam Integer port,
                                                         @RequestParam String databaseName,
                                                         @RequestParam String username,
                                                         @RequestParam String password) {
        boolean isConnected = postgreSQLService.testDatabaseConnection(host, port, databaseName, username, password);
        return ResponseEntity.ok(isConnected);
    }
    
    // Health Check
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("PostgreSQL Service is running");
    }
}

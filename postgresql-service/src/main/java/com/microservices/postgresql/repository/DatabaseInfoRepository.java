package com.microservices.postgresql.repository;

import com.microservices.postgresql.entity.DatabaseInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DatabaseInfoRepository extends JpaRepository<DatabaseInfo, Long> {
    
    List<DatabaseInfo> findByStatus(String status);
    
    List<DatabaseInfo> findByHost(String host);
    
    @Query("SELECT d FROM DatabaseInfo d WHERE d.databaseName = :databaseName")
    List<DatabaseInfo> findByDatabaseName(@Param("databaseName") String databaseName);
    
    @Query("SELECT d FROM DatabaseInfo d WHERE d.status = :status AND d.host = :host")
    List<DatabaseInfo> findByStatusAndHost(@Param("status") String status, @Param("host") String host);
    
    @Query("SELECT COUNT(d) FROM DatabaseInfo d WHERE d.status = 'ACTIVE'")
    Long countActiveDatabases();
    
    @Query("SELECT d FROM DatabaseInfo d WHERE d.currentConnections > d.maxConnections * 0.8")
    List<DatabaseInfo> findHighConnectionUsageDatabases();
}

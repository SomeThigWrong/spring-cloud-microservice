package com.microservices.postgresql.repository;

import com.microservices.postgresql.entity.ConnectionPool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConnectionPoolRepository extends JpaRepository<ConnectionPool, Long> {
    
    List<ConnectionPool> findByStatus(String status);
    
    List<ConnectionPool> findByDatabaseId(Long databaseId);
    
    @Query("SELECT c FROM ConnectionPool c WHERE c.poolName = :poolName")
    List<ConnectionPool> findByPoolName(@Param("poolName") String poolName);
    
    @Query("SELECT c FROM ConnectionPool c WHERE c.status = :status AND c.databaseId = :databaseId")
    List<ConnectionPool> findByStatusAndDatabaseId(@Param("status") String status, @Param("databaseId") Long databaseId);
    
    @Query("SELECT c FROM ConnectionPool c WHERE c.currentConnections > c.maxConnections * 0.9")
    List<ConnectionPool> findHighUsagePools();
    
    @Query("SELECT SUM(c.currentConnections) FROM ConnectionPool c WHERE c.databaseId = :databaseId")
    Long getTotalConnectionsForDatabase(@Param("databaseId") Long databaseId);
}

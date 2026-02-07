package com.microservices.order.repository;

import com.microservices.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    List<Order> findByPlantId(Long plantId);
    
    List<Order> findBySupplierId(Long supplierId);
    
    List<Order> findByOrderStatus(Order.OrderStatus orderStatus);
    
    List<Order> findByOrderDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT o FROM Order o WHERE o.plantId = :plantId AND o.orderStatus = :status")
    List<Order> findByPlantIdAndStatus(@Param("plantId") Long plantId, 
                                      @Param("status") Order.OrderStatus status);
    
    @Query("SELECT o FROM Order o WHERE o.supplierId = :supplierId AND o.orderStatus = :status")
    List<Order> findBySupplierIdAndStatus(@Param("supplierId") Long supplierId, 
                                         @Param("status") Order.OrderStatus status);
}

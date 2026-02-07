package com.microservices.returngoods.repository;

import com.microservices.returngoods.entity.ReturnGoods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReturnGoodsRepository extends JpaRepository<ReturnGoods, Long> {
    
    List<ReturnGoods> findByPlantId(Long plantId);
    
    List<ReturnGoods> findBySupplierId(Long supplierId);
    
    List<ReturnGoods> findByReturnStatus(ReturnGoods.ReturnStatus returnStatus);
    
    @Query("SELECT rg FROM ReturnGoods rg WHERE rg.plantId = :plantId AND rg.returnStatus = :status")
    List<ReturnGoods> findByPlantIdAndStatus(@Param("plantId") Long plantId, 
                                            @Param("status") ReturnGoods.ReturnStatus status);
    
    @Query("SELECT rg FROM ReturnGoods rg WHERE rg.supplierId = :supplierId AND rg.returnStatus = :status")
    List<ReturnGoods> findBySupplierIdAndStatus(@Param("supplierId") Long supplierId, 
                                               @Param("status") ReturnGoods.ReturnStatus status);
}


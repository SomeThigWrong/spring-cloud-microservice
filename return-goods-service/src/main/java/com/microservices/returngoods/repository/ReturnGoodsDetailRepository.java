package com.microservices.returngoods.repository;

import com.microservices.returngoods.entity.ReturnGoodsDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReturnGoodsDetailRepository extends JpaRepository<ReturnGoodsDetail, Long> {
    
    List<ReturnGoodsDetail> findByReturnGoodsId(Long returnGoodsId);
    
    List<ReturnGoodsDetail> findByMaterialId(Long materialId);
}


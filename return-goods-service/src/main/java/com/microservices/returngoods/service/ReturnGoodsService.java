package com.microservices.returngoods.service;

import com.microservices.returngoods.dto.ReturnGoodsRequest;
import com.microservices.returngoods.dto.ReturnGoodsResponse;
import com.microservices.returngoods.entity.ReturnGoods;
import com.microservices.returngoods.entity.ReturnGoodsDetail;
import com.microservices.returngoods.repository.ReturnGoodsRepository;
import com.microservices.returngoods.repository.ReturnGoodsDetailRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReturnGoodsService {
    
    private static final Logger logger = LoggerFactory.getLogger(ReturnGoodsService.class);
    
    @Autowired
    private ReturnGoodsRepository returnGoodsRepository;
    
    @Autowired
    private ReturnGoodsDetailRepository returnGoodsDetailRepository;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    public ReturnGoodsResponse createReturnGoods(ReturnGoodsRequest request) {
        logger.info("Creating return goods for plant: {} and supplier: {}", 
                   request.getPlantId(), request.getSupplierId());
        
        // Create ReturnGoods entity
        ReturnGoods returnGoods = new ReturnGoods(
            request.getPlantId(),
            request.getSupplierId(),
            request.getPlantName(),
            request.getSupplierName(),
            request.getReturnDate(),
            ReturnGoods.ReturnStatus.PENDING
        );
        
        returnGoods = returnGoodsRepository.save(returnGoods);
        
        // Create ReturnGoodsDetail entities
        final Long returnGoodsId = returnGoods.getId();
        List<ReturnGoodsDetail> details = request.getReturnGoodsDetails().stream()
            .map(detailRequest -> {
                ReturnGoodsDetail detail = new ReturnGoodsDetail(
                    returnGoodsId,
                    detailRequest.getMaterialId(),
                    detailRequest.getMaterialName(),
                    detailRequest.getReturnQuantity(),
                    detailRequest.getDeliveryQuantity(),
                    detailRequest.getReceivingQuantity(),
                    detailRequest.getOrderUnit()
                );
                return returnGoodsDetailRepository.save(detail);
            })
            .collect(Collectors.toList());
        
        returnGoods.setReturnGoodsDetails(details);
        
        // Publish event to Kafka
        publishReturnGoodsCreatedEvent(returnGoods);
        
        logger.info("Return goods created successfully with ID: {}", returnGoods.getId());
        return new ReturnGoodsResponse(returnGoods);
    }
    
    public ReturnGoodsResponse getReturnGoodsById(Long id) {
        logger.info("Fetching return goods with ID: {}", id);
        
        Optional<ReturnGoods> returnGoods = returnGoodsRepository.findById(id);
        if (returnGoods.isPresent()) {
            return new ReturnGoodsResponse(returnGoods.get());
        } else {
            throw new RuntimeException("Return goods not found with ID: " + id);
        }
    }
    
    public List<ReturnGoodsResponse> getAllReturnGoods() {
        logger.info("Fetching all return goods");
        
        return returnGoodsRepository.findAll().stream()
            .map(ReturnGoodsResponse::new)
            .collect(Collectors.toList());
    }
    
    public List<ReturnGoodsResponse> getReturnGoodsByPlantId(Long plantId) {
        logger.info("Fetching return goods for plant: {}", plantId);
        
        return returnGoodsRepository.findByPlantId(plantId).stream()
            .map(ReturnGoodsResponse::new)
            .collect(Collectors.toList());
    }
    
    public List<ReturnGoodsResponse> getReturnGoodsBySupplierId(Long supplierId) {
        logger.info("Fetching return goods for supplier: {}", supplierId);
        
        return returnGoodsRepository.findBySupplierId(supplierId).stream()
            .map(ReturnGoodsResponse::new)
            .collect(Collectors.toList());
    }
    
    public ReturnGoodsResponse updateReturnGoodsStatus(Long id, ReturnGoods.ReturnStatus status) {
        logger.info("Updating return goods status for ID: {} to status: {}", id, status);
        
        Optional<ReturnGoods> returnGoodsOpt = returnGoodsRepository.findById(id);
        if (returnGoodsOpt.isPresent()) {
            ReturnGoods returnGoods = returnGoodsOpt.get();
            returnGoods.setReturnStatus(status);
            returnGoods = returnGoodsRepository.save(returnGoods);
            
            // Publish status update event
            publishReturnGoodsStatusUpdatedEvent(returnGoods);
            
            logger.info("Return goods status updated successfully for ID: {}", id);
            return new ReturnGoodsResponse(returnGoods);
        } else {
            throw new RuntimeException("Return goods not found with ID: " + id);
        }
    }
    
    public void deleteReturnGoods(Long id) {
        logger.info("Deleting return goods with ID: {}", id);
        
        if (returnGoodsRepository.existsById(id)) {
            returnGoodsRepository.deleteById(id);
            logger.info("Return goods deleted successfully with ID: {}", id);
        } else {
            throw new RuntimeException("Return goods not found with ID: " + id);
        }
    }
    
    private void publishReturnGoodsCreatedEvent(ReturnGoods returnGoods) {
        try {
            kafkaTemplate.send("return-goods-created", returnGoods);
            logger.info("Published return goods created event for ID: {}", returnGoods.getId());
        } catch (Exception e) {
            logger.error("Failed to publish return goods created event", e);
        }
    }
    
    private void publishReturnGoodsStatusUpdatedEvent(ReturnGoods returnGoods) {
        try {
            kafkaTemplate.send("return-goods-status-updated", returnGoods);
            logger.info("Published return goods status updated event for ID: {}", returnGoods.getId());
        } catch (Exception e) {
            logger.error("Failed to publish return goods status updated event", e);
        }
    }
}


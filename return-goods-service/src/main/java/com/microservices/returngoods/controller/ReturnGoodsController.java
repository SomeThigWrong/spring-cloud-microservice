package com.microservices.returngoods.controller;

import com.microservices.returngoods.dto.ReturnGoodsRequest;
import com.microservices.returngoods.dto.ReturnGoodsResponse;
import com.microservices.returngoods.entity.ReturnGoods;
import com.microservices.returngoods.service.ReturnGoodsService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/returns")
@CrossOrigin(origins = "*")
public class ReturnGoodsController {
    
    private static final Logger logger = LoggerFactory.getLogger(ReturnGoodsController.class);
    
    @Autowired
    private ReturnGoodsService returnGoodsService;
    
    @PostMapping
    public ResponseEntity<ReturnGoodsResponse> createReturnGoods(@Valid @RequestBody ReturnGoodsRequest request) {
        logger.info("Received request to create return goods for plant: {} and supplier: {}", 
                   request.getPlantId(), request.getSupplierId());
        
        try {
            ReturnGoodsResponse response = returnGoodsService.createReturnGoods(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            logger.error("Error creating return goods", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ReturnGoodsResponse> getReturnGoodsById(@PathVariable Long id) {
        logger.info("Received request to get return goods with ID: {}", id);
        
        try {
            ReturnGoodsResponse response = returnGoodsService.getReturnGoodsById(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            logger.error("Return goods not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error("Error fetching return goods with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<ReturnGoodsResponse>> getAllReturnGoods() {
        logger.info("Received request to get all return goods");
        
        try {
            List<ReturnGoodsResponse> responses = returnGoodsService.getAllReturnGoods();
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            logger.error("Error fetching all return goods", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/plant/{plantId}")
    public ResponseEntity<List<ReturnGoodsResponse>> getReturnGoodsByPlantId(@PathVariable Long plantId) {
        logger.info("Received request to get return goods for plant: {}", plantId);
        
        try {
            List<ReturnGoodsResponse> responses = returnGoodsService.getReturnGoodsByPlantId(plantId);
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            logger.error("Error fetching return goods for plant: {}", plantId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/supplier/{supplierId}")
    public ResponseEntity<List<ReturnGoodsResponse>> getReturnGoodsBySupplierId(@PathVariable Long supplierId) {
        logger.info("Received request to get return goods for supplier: {}", supplierId);
        
        try {
            List<ReturnGoodsResponse> responses = returnGoodsService.getReturnGoodsBySupplierId(supplierId);
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            logger.error("Error fetching return goods for supplier: {}", supplierId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<ReturnGoodsResponse> updateReturnGoodsStatus(
            @PathVariable Long id, 
            @RequestParam ReturnGoods.ReturnStatus status) {
        logger.info("Received request to update return goods status for ID: {} to status: {}", id, status);
        
        try {
            ReturnGoodsResponse response = returnGoodsService.updateReturnGoodsStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            logger.error("Return goods not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error("Error updating return goods status for ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReturnGoods(@PathVariable Long id) {
        logger.info("Received request to delete return goods with ID: {}", id);
        
        try {
            returnGoodsService.deleteReturnGoods(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            logger.error("Return goods not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error("Error deleting return goods with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}


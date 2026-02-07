package com.microservices.category.service;

import com.microservices.category.entity.Supplier;
import com.microservices.category.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SupplierService {
    
    @Autowired
    private SupplierRepository supplierRepository;
    
    public Supplier createSupplier(Supplier supplier) {
        // Check if supplier code already exists
        Optional<Supplier> existing = supplierRepository.findBySupplierCode(supplier.getSupplierCode());
        if (existing.isPresent()) {
            throw new RuntimeException("Supplier with supplier code " + supplier.getSupplierCode() + " already exists");
        }
        return supplierRepository.save(supplier);
    }
    
    public Supplier getSupplierById(Long supplierId) {
        return supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + supplierId));
    }
    
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }
    
    public Supplier updateSupplier(Long supplierId, Supplier supplier) {
        Supplier existingSupplier = getSupplierById(supplierId);
        
        // Check if the new supplier code conflicts with another supplier
        Optional<Supplier> existing = supplierRepository.findBySupplierCode(supplier.getSupplierCode());
        if (existing.isPresent() && !existing.get().getSupplierId().equals(supplierId)) {
            throw new RuntimeException("Supplier with supplier code " + supplier.getSupplierCode() + " already exists");
        }
        
        existingSupplier.setSupplierCode(supplier.getSupplierCode());
        existingSupplier.setSupplierName(supplier.getSupplierName());
        
        return supplierRepository.save(existingSupplier);
    }
    
    public void deleteSupplier(Long supplierId) {
        Supplier supplier = getSupplierById(supplierId);
        supplierRepository.delete(supplier);
    }
    
    public Optional<Supplier> findBySupplierCode(String supplierCode) {
        return supplierRepository.findBySupplierCode(supplierCode);
    }
}



package com.microservices.category.service;

import com.microservices.category.entity.Product;
import com.microservices.category.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public Product createProduct(Product product) {
        // Check if product code already exists
        Optional<Product> existing = productRepository.findByProductCode(product.getProductCode());
        if (existing.isPresent()) {
            throw new RuntimeException("Product with product code " + product.getProductCode() + " already exists");
        }
        return productRepository.save(product);
    }
    
    public Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
    }
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public Product updateProduct(Long productId, Product product) {
        Product existingProduct = getProductById(productId);
        
        // Check if the new product code conflicts with another product
        Optional<Product> existing = productRepository.findByProductCode(product.getProductCode());
        if (existing.isPresent() && !existing.get().getProductId().equals(productId)) {
            throw new RuntimeException("Product with product code " + product.getProductCode() + " already exists");
        }
        
        existingProduct.setProductCode(product.getProductCode());
        existingProduct.setProductName(product.getProductName());
        
        return productRepository.save(existingProduct);
    }
    
    public void deleteProduct(Long productId) {
        Product product = getProductById(productId);
        productRepository.delete(product);
    }
    
    public Optional<Product> findByProductCode(String productCode) {
        return productRepository.findByProductCode(productCode);
    }
}



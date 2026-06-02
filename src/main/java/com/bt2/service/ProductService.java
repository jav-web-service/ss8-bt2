package com.bt2.service;

import com.bt2.repository.InventoryLogRepository;
import com.bt2.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryLogRepository inventoryLogRepository;

    public ProductService(ProductRepository productRepository, InventoryLogRepository inventoryLogRepository) {
        this.productRepository = productRepository;
        this.inventoryLogRepository = inventoryLogRepository;
    }

    // Business logic only. No security, logging, or timing here.

    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.incrementQuantityBySku(sku, quantity);
        if (updated == 0) {
            // product may not exist
            throw new RuntimeException("Product not found: " + sku);
        }
    }

    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.decrementQuantityBySkuIfEnough(sku, quantity);
        if (updated == 0) {
            if (productRepository.existsBySku(sku)) {
                throw new RuntimeException("Insufficient quantity for sku: " + sku);
            } else {
                throw new RuntimeException("Product not found: " + sku);
            }
        }
    }

    public Map<String, Object> inspectInventory(String username, String role) {
        Integer totalQty = productRepository.totalQuantity();
        Double totalVal = productRepository.totalValue();
        Map<String, Object> result = new HashMap<>();
        result.put("totalQuantity", totalQty == null ? 0 : totalQty);
        result.put("totalValue", totalVal == null ? 0.0 : totalVal);
        return result;
    }

    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}


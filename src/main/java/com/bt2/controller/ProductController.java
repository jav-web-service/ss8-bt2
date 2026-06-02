package com.bt2.controller;

import com.bt2.dto.StockRequest;
import com.bt2.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<?> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok().body("Stock in successful");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<?> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok().body("Stock out successful");
    }

    @GetMapping("/inspect")
    public ResponseEntity<Map<String, Object>> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        Map<String, Object> summary = productService.inspectInventory(username, role);
        return ResponseEntity.ok(summary);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id
    ) {
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok().body("Deleted");
    }
}


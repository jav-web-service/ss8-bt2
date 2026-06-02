package com.bt2.aspect;

import com.bt2.entity.InventoryLog;
import com.bt2.repository.InventoryLogRepository;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditAspect {

    private final InventoryLogRepository inventoryLogRepository;

    public AuditAspect(InventoryLogRepository inventoryLogRepository) {
        this.inventoryLogRepository = inventoryLogRepository;
    }

    @AfterReturning("execution(* com.bt2.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)")
    public void afterStockIn(String sku, int quantity, String username, String role) {
        String detail = String.format("%s - User: %s performed STOCK_IN successfully. Quantity changed: %d", LocalDateTime.now(), username, quantity);
        InventoryLog log = new InventoryLog(LocalDateTime.now(), username, "STOCK_IN", detail);
        inventoryLogRepository.save(log);
    }

    @AfterReturning("execution(* com.bt2.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)")
    public void afterStockOut(String sku, int quantity, String username, String role) {
        String detail = String.format("%s - User: %s performed STOCK_OUT successfully. Quantity changed: %d", LocalDateTime.now(), username, quantity);
        InventoryLog log = new InventoryLog(LocalDateTime.now(), username, "STOCK_OUT", detail);
        inventoryLogRepository.save(log);
    }
}


package com.bt2.repository;

import com.bt2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findBySku(String sku);

    boolean existsBySku(String sku);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :qty where p.sku = :sku")
    int incrementQuantityBySku(@Param("sku") String sku, @Param("qty") int qty);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity - :qty where p.sku = :sku and p.quantity >= :qty")
    int decrementQuantityBySkuIfEnough(@Param("sku") String sku, @Param("qty") int qty);

    @Query("select sum(p.quantity) from Product p")
    Integer totalQuantity();

    @Query("select sum(p.quantity * p.price) from Product p")
    Double totalValue();
}


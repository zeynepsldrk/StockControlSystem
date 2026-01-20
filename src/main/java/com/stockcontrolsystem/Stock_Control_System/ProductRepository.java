package com.stockcontrolsystem.Stock_Control_System;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/*
*ProductRepository, Product entity’si için veritabanı
*işlemlerini Spring Data JPA üzerinden otomatik olarak sağlayan erişim katmanıdır.
* */

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByName(String name);
    List<Product> findByPriceBetween(double minPrice, double maxPrice);
}

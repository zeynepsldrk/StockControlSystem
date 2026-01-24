package com.stockcontrolsystem.Stock_Control_System.Service;

import com.stockcontrolsystem.Stock_Control_System.Entity.Product;
import java.util.List;
import java.util.Optional;

@SuppressWarnings("unused")
public interface ProductService {
    List<Product> findAllProducts();
    Optional<Product> findProductById(Long id);
    List<Product> findProductsByName(String name);
    List<Product> findProductsByPriceRange(double minPrice, double maxPrice);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
}
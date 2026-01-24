package com.stockcontrolsystem.Stock_Control_System.Service;

import com.stockcontrolsystem.Stock_Control_System.Entity.Product;
import com.stockcontrolsystem.Stock_Control_System.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SuppressWarnings("unused")
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> findProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> findProductsByName(String name) {
        return productRepository.findByName(name);
    }

    @Override
    public List<Product> findProductsByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    @Override
    public Product createProduct(Product product) {
        // Validasyon
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Ürün adı boş olamaz");
        }
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz");
        }
        if (product.getAmount() < 0) {
            throw new IllegalArgumentException("Stok miktarı negatif olamaz");
        }

        // Zaman damgası ekle
        product.setCreatedTime(LocalDateTime.now());
        product.setUpdatedTime(LocalDateTime.now());

        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        // Ürün var mı kontrol et
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("ID " + id + " ile ürün bulunamadı");
        }

        // Validasyon
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Ürün adı boş olamaz");
        }
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz");
        }
        if (product.getAmount() < 0) {
            throw new IllegalArgumentException("Stok miktarı negatif olamaz");
        }

        // ID'yi set et ve güncelleme zamanını ekle
        product.setId(id);
        product.setUpdatedTime(LocalDateTime.now());

        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("ID " + id + " ile ürün bulunamadı");
        }
        productRepository.deleteById(id);
    }
}
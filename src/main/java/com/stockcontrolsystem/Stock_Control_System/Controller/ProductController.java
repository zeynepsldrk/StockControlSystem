package com.stockcontrolsystem.Stock_Control_System.Controller;

import com.stockcontrolsystem.Stock_Control_System.Entity.Product;
import com.stockcontrolsystem.Stock_Control_System.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/*
 * Kullanıcıdan gelen http istekleri doğru alana yönlendiren katmandır.
 * Controller url dinler /products gibi. Gelen veriyi java nesnesine dönüştürür.
 * Veritabanı işlemlerini dependency injection ile service katmanına yaptırır.
 * Sonucu response döner yani cevaptır doğru çalışırsa http status code u döner.
 *
 * Request Body: gönderilen ya da alınan verinin kendisi json halidir. @RequestBody ile nesneye dönüştürür.
 * */

@SuppressWarnings("unused")
@RestController
public class ProductController {

    @Autowired
    private ProductService productService; // Repository yerine Service kullanılıyor

    // Yeni ürün oluştur
    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        try {
            Product savedProduct = productService.createProduct(product);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Tüm ürünleri getir
    @GetMapping("/products")
    public List<Product> displayAllProducts() {
        return productService.findAllProducts();
    }

    // Ürün güncelle
    @PutMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(@RequestBody Product product, @PathVariable long id) {
        try {
            Product updatedProduct = productService.updateProduct(id, product);
            return ResponseEntity.ok(updatedProduct);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Ürün sil
    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@RequestBody Product product, @PathVariable long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
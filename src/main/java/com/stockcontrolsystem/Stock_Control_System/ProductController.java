package com.stockcontrolsystem.Stock_Control_System;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/*
* Kullanıcıdan gelen http istekleri doğru alana yönlendiren katmandır.
* Controller url dinler /product gibi. Gelen veriyi java nesnesine dönüştürür.
* Veritabanı işlemlerini dependecy injection ile repository ye yaptırır.
* Sonucu response döner yani cevaptır doğru çalışırsa http status code u döner.
*
* Request Body: gönderilen ya da alınan verinin kendisi json halidir. @RequestBody ile nesneye dönüştürür.
* */

@RestController
public class ProductController {
    @Autowired
    ProductRepository productRepository;

    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product)
    {
        Product savedProduct = productRepository.save(product);
        return savedProduct;
    }

    @GetMapping("/products")
    public List<Product> displayAllProducts()
    {
        return productRepository.findAll();
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@RequestBody Product product, @PathVariable long id)
    {
        product.setId(id); //id varsa update yapılır
        return productRepository.save(product);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@RequestBody Product product, @PathVariable long id)
    {
        product.setId(id); //id varsa update yapılır
        productRepository.delete(product);
        return ResponseEntity.ok().build();
    }
}

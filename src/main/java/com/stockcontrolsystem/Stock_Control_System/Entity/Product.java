package com.stockcontrolsystem.Stock_Control_System.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Veritabanındaki ürün tablosunun Java tarafındaki karşılığı olan entity sınıfıdır.

@Data
@NoArgsConstructor
@Entity
public class Product {

    @Id //buradaki primary key, JPA standardının bir parçası olan
            // jakarta.persistence.Id anotasyonu kullnılarak temsil edilir.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // veritabanında oluşacak her primary key için benzersiz idler oluşturmayı sağlar.
    private long id;
    private String name;
    private double price;
    private int amount;
    private boolean status;
    private String description;
    private String imageUrl;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;

    @PrePersist
    public void onCreate() {
        this.createdTime = LocalDateTime.now();
        this.updatedTime = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedTime = LocalDateTime.now();
    }

}

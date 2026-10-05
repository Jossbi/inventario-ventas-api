package com.example.inventarioventasapi.repository;

import com.example.inventarioventasapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

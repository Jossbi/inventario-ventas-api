package com.example.inventarioventasapi.repository;

import com.example.inventarioventasapi.entity.Sale;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Override
    @EntityGraph(attributePaths = {"client", "items", "items.product"})
    List<Sale> findAll();

    @Override
    @EntityGraph(attributePaths = {"client", "items", "items.product"})
    Optional<Sale> findById(Long id);
}

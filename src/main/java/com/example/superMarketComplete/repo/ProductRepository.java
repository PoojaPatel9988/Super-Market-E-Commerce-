package com.example.superMarketComplete.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.superMarketComplete.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByCategory_CategoryId(Long categoryId, Pageable pageable);
}

package com.example.superMarketComplete.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.superMarketComplete.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

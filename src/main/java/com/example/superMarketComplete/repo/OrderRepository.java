package com.example.superMarketComplete.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.superMarketComplete.model.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}

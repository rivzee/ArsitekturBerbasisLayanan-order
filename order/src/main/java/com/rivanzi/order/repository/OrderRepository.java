package com.rivanzi.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rivanzi.order.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

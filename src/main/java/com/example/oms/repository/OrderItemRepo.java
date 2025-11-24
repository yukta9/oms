package com.example.oms.repository;

import com.example.oms.model.OrderItemModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderItemRepo extends JpaRepository<OrderItemModel, UUID> {
}

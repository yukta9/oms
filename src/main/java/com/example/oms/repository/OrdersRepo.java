package com.example.oms.repository;

import com.example.oms.model.OrdersModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrdersRepo extends JpaRepository<OrdersModel, UUID> {
}

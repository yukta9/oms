package com.example.oms.service;

import com.example.oms.DTOs.CreateOrderDTO;
import com.example.oms.model.OrdersModel;

import java.util.UUID;

public interface OrdersService {
    public OrdersModel createOrder(CreateOrderDTO orderDTO);
    public OrdersModel getOrder(UUID id);
}

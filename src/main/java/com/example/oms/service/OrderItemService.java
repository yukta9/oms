package com.example.oms.service;

import com.example.oms.DTOs.CreateOrderItemDTO;
import com.example.oms.model.OrderItemModel;

import java.util.UUID;

public interface OrderItemService {
    public OrderItemModel createOrderItem(CreateOrderItemDTO orderItemDTO);
    public OrderItemModel getOrderItem(UUID id);
}

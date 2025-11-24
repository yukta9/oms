package com.example.oms.service.impl;


import com.example.oms.DTOs.CreateOrderItemDTO;
import com.example.oms.model.OrderItemModel;
import com.example.oms.model.OrdersModel;
import com.example.oms.model.ProductsModel;
import com.example.oms.model.UserModel;
import com.example.oms.repository.OrderItemRepo;
import com.example.oms.service.OrderItemService;
import com.example.oms.service.OrdersService;
import com.example.oms.service.ProductService;
import com.example.oms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class OrderItemService_impl implements OrderItemService {
    @Autowired
    ProductService productService;
    @Autowired
    OrdersService ordersService;
    @Autowired
    OrderItemRepo orderItemRepo;

    @Override
    public OrderItemModel createOrderItem(CreateOrderItemDTO orderItemDTO){
        OrderItemModel orderItemModel = new OrderItemModel();
        orderItemModel.setPrice(orderItemDTO.getPrice());
        orderItemModel.setQuantity(orderItemDTO.getQuantity());
        orderItemModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        ProductsModel productsModel = productService.getProduct(UUID.fromString(orderItemDTO.getProduct_id()));
        orderItemModel.setProductsModel(productsModel);
        OrdersModel ordersModel = ordersService.getOrder(UUID.fromString(orderItemDTO.getOrder_id()));
        orderItemModel.setOrdersModel(ordersModel);
        orderItemRepo.save(orderItemModel);
        return orderItemModel;
    }

    @Override
    public OrderItemModel getOrderItem(UUID id){
        OrderItemModel orderItemModel = orderItemRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return orderItemModel;
    };
}

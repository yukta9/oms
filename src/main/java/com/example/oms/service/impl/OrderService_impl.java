package com.example.oms.service.impl;

import com.example.oms.DTOs.CreateOrderDTO;
import com.example.oms.model.OrdersModel;
import com.example.oms.model.UserModel;
import com.example.oms.repository.OrdersRepo;
import com.example.oms.service.OrdersService;
import com.example.oms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class OrderService_impl implements OrdersService {
    @Autowired
    UserService userService;
    @Autowired
    OrdersRepo ordersRepo;
    @Override
    public OrdersModel createOrder(CreateOrderDTO orderDTO){
        OrdersModel ordersModel = new OrdersModel();
        ordersModel.setStatus(orderDTO.getStatus());
        ordersModel.setTotal_amount(orderDTO.getTotal_amount());
        ordersModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        UserModel userModel = userService.getUser(UUID.fromString(orderDTO.getUser_id()));
        ordersModel.setUserModel(userModel);
        ordersRepo.save(ordersModel);
        return ordersModel;
    }

    @Override
    public OrdersModel getOrder(UUID id){
      OrdersModel ordersModel = ordersRepo.findById(id).orElseThrow(() -> new RuntimeException());
      return ordersModel;
    };
}

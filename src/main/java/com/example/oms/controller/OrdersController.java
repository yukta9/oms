package com.example.oms.controller;

import com.example.oms.DTOs.CreateOrderDTO;
import com.example.oms.model.OrdersModel;
import com.example.oms.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    @Autowired
    OrdersService ordersService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderDTO orderDTO){
        OrdersModel ordersModel = ordersService.createOrder(orderDTO);
        return ResponseEntity.ok(ordersModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable("id") String id){
        OrdersModel ordersModel = ordersService.getOrder(UUID.fromString(id));
        return ResponseEntity.ok(ordersModel);
    }
}

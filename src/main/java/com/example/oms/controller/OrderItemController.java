package com.example.oms.controller;


import com.example.oms.DTOs.CreateOrderItemDTO;
import com.example.oms.model.OrderItemModel;
import com.example.oms.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/order-item")
public class OrderItemController {
    @Autowired
    OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<?> createOrderItem(@RequestBody CreateOrderItemDTO orderItemDTO){
        OrderItemModel orderItemModel = orderItemService.createOrderItem(orderItemDTO);
        return ResponseEntity.ok(orderItemModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderItem(@PathVariable("id") String id){
        OrderItemModel orderItemModel = orderItemService.getOrderItem(UUID.fromString(id));
        return ResponseEntity.ok(orderItemModel);
    }
}

package com.example.oms.DTOs;

import java.sql.Timestamp;

public class CreateOrderItemDTO {
    private String order_id, product_id;
    private Integer quantity;
    private double price;
    private Timestamp created_at;

    public CreateOrderItemDTO(){};
    public CreateOrderItemDTO(String order_id, String product_id, Integer quantity, double price, Timestamp created_at){
        this.price = price;
        this.created_at = created_at;
        this.order_id = order_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }
}

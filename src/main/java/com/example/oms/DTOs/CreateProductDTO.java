package com.example.oms.DTOs;

import java.sql.Timestamp;
import java.util.UUID;

public class CreateProductDTO {
    private String name, description, category_id;
    private double price;
    private Integer stock;
    public CreateProductDTO(){};
    public CreateProductDTO(String name, String description, String category_id, double price, Integer stock, Timestamp created_at){
        this.name = name;
        this.description = description;
        this.category_id = category_id;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory_id() {
        return category_id;
    }

    public void setCategory_id(String category_id) {
        this.category_id = category_id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

}

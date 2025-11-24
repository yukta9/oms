package com.example.oms.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "order_items")
public class OrderItemModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID id;
    private Integer quantity;
    private double price;
    private Timestamp created_at;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id", referencedColumnName = "id")
    private OrdersModel ordersModel;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private ProductsModel productsModel;

    public OrderItemModel(){};
    public OrderItemModel(UUID id,Integer quantity, double price, Timestamp created_at, OrdersModel ordersModel, ProductsModel productsModel){
        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.created_at = created_at;
        this.ordersModel = ordersModel;
        this.productsModel = productsModel;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public OrdersModel getOrdersModel() {
        return ordersModel;
    }

    public void setOrdersModel(OrdersModel ordersModel) {
        this.ordersModel = ordersModel;
    }

    public ProductsModel getProductsModel() {
        return productsModel;
    }

    public void setProductsModel(ProductsModel productsModel) {
        this.productsModel = productsModel;
    }
}
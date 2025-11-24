package com.example.oms.DTOs;

import java.sql.Timestamp;
import java.util.UUID;

public class CreateOrderDTO {
    private String status, user_id;
    private double total_amount;
    private Timestamp created_at;

    public CreateOrderDTO(){};
    public CreateOrderDTO(String status, String user_id, double total_amount, Timestamp created_at){
        this.user_id = user_id;
        this.status = status;
        this.total_amount = total_amount;
        this.created_at = created_at;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }
}

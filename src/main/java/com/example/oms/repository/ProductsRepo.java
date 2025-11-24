package com.example.oms.repository;

import com.example.oms.model.ProductsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductsRepo extends JpaRepository<ProductsModel, UUID> {
}

package com.example.oms.repository;

import com.example.oms.model.CategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepo extends JpaRepository<CategoryModel, UUID> {
}

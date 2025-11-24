package com.example.oms.service;

import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.model.CategoryModel;

import java.util.UUID;

public interface CategoryService {
    public CategoryModel createCategory(CategoryModel categoryModel);
    public CategoryModel getCategory(UUID id);
    public CategoryModel updateCategory(CategoryModel categoryModel);
    public SuccessMsgDTO deleteCategory(UUID id);
}

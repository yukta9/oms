package com.example.oms.service.impl;

import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.model.CategoryModel;
import com.example.oms.repository.CategoryRepo;
import com.example.oms.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class CategoryService_impl implements CategoryService {
    @Autowired
    CategoryRepo categoryRepo;
    @Override
    public CategoryModel createCategory(CategoryModel categoryModel){
        CategoryModel categoryModel1 = new CategoryModel();
        categoryModel1.setName(categoryModel.getName());
        categoryModel1.setDescription(categoryModel.getDescription());
        categoryModel1.setCreated_at(new Timestamp(System.currentTimeMillis()));
        categoryRepo.save(categoryModel1);
        return categoryModel1;
    };
    @Override
    public CategoryModel getCategory(UUID id){
        CategoryModel categoryModel = categoryRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return categoryModel;
    };
    @Override
    public CategoryModel updateCategory(CategoryModel categoryModel){
        CategoryModel categoryModel1 = categoryRepo.save(categoryModel);
        return categoryModel1;
    };
    @Override
    public SuccessMsgDTO deleteCategory(UUID id){
        categoryRepo.deleteById(id);
        return new SuccessMsgDTO("Category deleted!");
    };
}

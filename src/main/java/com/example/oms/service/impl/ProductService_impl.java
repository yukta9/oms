package com.example.oms.service.impl;

import com.example.oms.DTOs.CreateProductDTO;
import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.DTOs.UpdateProductDTO;
import com.example.oms.model.CategoryModel;
import com.example.oms.model.ProductsModel;
import com.example.oms.repository.ProductsRepo;
import com.example.oms.service.CategoryService;
import com.example.oms.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class ProductService_impl implements ProductService {
    @Autowired
    ProductsRepo productsRepo;
    @Autowired
    CategoryService categoryService;
    @Override
    public ProductsModel createProduct(CreateProductDTO productDTO){
        ProductsModel productsModel = new ProductsModel();
        productsModel.setName(productDTO.getName());
        productsModel.setDescription(productDTO.getDescription());
        productsModel.setPrice(productDTO.getPrice());
        productsModel.setStock(productDTO.getStock());
        productsModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        CategoryModel categoryModel = categoryService.getCategory(UUID.fromString(productDTO.getCategory_id()));
        productsModel.setCategoryModel(categoryModel);
        productsRepo.save(productsModel);
        return productsModel;
    };

    @Override
    public ProductsModel getProduct(UUID id){
        ProductsModel productsModel = productsRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return productsModel;
    };

    @Override
    public ProductsModel updateProduct(UpdateProductDTO updateProductDTO){
        ProductsModel productsModel = productsRepo.findById(UUID.fromString(updateProductDTO.getId())).orElseThrow(() -> new RuntimeException());
        productsModel.setName(updateProductDTO.getName());
        productsModel.setDescription(updateProductDTO.getDescription());
        productsModel.setPrice(updateProductDTO.getPrice());
        productsModel.setStock(updateProductDTO.getStock());
        CategoryModel categoryModel = categoryService.getCategory(UUID.fromString(updateProductDTO.getCategory_id()));
        productsModel.setCategoryModel(categoryModel);
        productsRepo.save(productsModel);
        return productsModel;
    };

    @Override
    public SuccessMsgDTO deleteProduct(UUID id){
        productsRepo.deleteById(id);
        return new SuccessMsgDTO("Deleted product successfully!");
    }
}

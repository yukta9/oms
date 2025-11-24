package com.example.oms.service;

import com.example.oms.DTOs.CreateProductDTO;
import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.DTOs.UpdateProductDTO;
import com.example.oms.model.ProductsModel;

import java.util.UUID;

public interface ProductService {
    public ProductsModel createProduct(CreateProductDTO productDTO);
    public ProductsModel getProduct(UUID id);

    public ProductsModel updateProduct(UpdateProductDTO updateProductDTO);

    public SuccessMsgDTO deleteProduct(UUID id);
}

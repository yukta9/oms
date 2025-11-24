package com.example.oms.controller;


import com.example.oms.DTOs.CreateProductDTO;
import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.DTOs.UpdateProductDTO;
import com.example.oms.model.ProductsModel;
import com.example.oms.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService productService;
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody CreateProductDTO createProductDTO){
        ProductsModel productsModel = productService.createProduct(createProductDTO);
        return ResponseEntity.ok(productsModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable("id") String id){
        ProductsModel productsModel = productService.getProduct(UUID.fromString(id));
        return ResponseEntity.ok(productsModel);
    }

    @PutMapping
    public ResponseEntity<?> updateProduct(@RequestBody UpdateProductDTO updateProductDTO){
        ProductsModel productsModel = productService.updateProduct(updateProductDTO);
        return ResponseEntity.ok(productsModel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable("id") String id){
        SuccessMsgDTO successMsgDTO = productService.deleteProduct(UUID.fromString(id));
        return ResponseEntity.ok(successMsgDTO);
    }
}

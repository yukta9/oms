package com.example.oms.controller;

import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.model.CategoryModel;
import com.example.oms.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    CategoryService categoryService;
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CategoryModel categoryModel){
        CategoryModel categoryModel1 = categoryService.createCategory(categoryModel);
        return ResponseEntity.ok(categoryModel1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategory(@PathVariable("id") String id){
        CategoryModel categoryModel = categoryService.getCategory(UUID.fromString(id));
        return ResponseEntity.ok(categoryModel);
    }

    @PutMapping
    public ResponseEntity<?> updateCategory(@RequestBody CategoryModel categoryModel){
        CategoryModel categoryModel1 = categoryService.updateCategory(categoryModel);
        return ResponseEntity.ok(categoryModel1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable("id") String id){
        SuccessMsgDTO successMsgDTO = categoryService.deleteCategory(UUID.fromString(id));
        return ResponseEntity.ok(successMsgDTO);
    }
}

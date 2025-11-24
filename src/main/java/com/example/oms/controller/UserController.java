package com.example.oms.controller;

import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.model.UserModel;
import com.example.oms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
//    @PostMapping
//    public ResponseEntity<?> createUser(@RequestBody UserModel userModel){
//        UserModel userModel1 = userService.createUser(userModel);
//        return ResponseEntity.ok(userModel1);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable("id") String id){
        UserModel userModel = userService.getUser(UUID.fromString(id));
        return ResponseEntity.ok(userModel);
    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody UserModel userModel){
        UserModel userModel1 = userService.updateUser(userModel);
        return ResponseEntity.ok(userModel1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id") String id){
        SuccessMsgDTO msgDTO = userService.deleteUser(UUID.fromString(id));
        return ResponseEntity.ok(msgDTO);
    }
}

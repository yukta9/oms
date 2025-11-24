package com.example.oms.controller;


import com.example.oms.DTOs.LoginDTO;
import com.example.oms.DTOs.SignUpResponseDTO;
import com.example.oms.model.UserModel;
import com.example.oms.security.JWTutils;
import com.example.oms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    JWTutils jwTutils;
    @Autowired
    UserService userService;
    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody UserModel userModel){
        SignUpResponseDTO sign = userService.createUser(userModel);
        return ResponseEntity.ok(sign);
    }

    @PostMapping("/login")
    public ResponseEntity<?> logIn(@RequestBody LoginDTO loginDTO){
        String token = userService.logIn(loginDTO);
        return ResponseEntity.ok(token);
    }
}

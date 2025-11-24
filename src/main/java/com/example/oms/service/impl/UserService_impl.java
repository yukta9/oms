package com.example.oms.service.impl;

import com.example.oms.DTOs.LoginDTO;
import com.example.oms.DTOs.SignUpResponseDTO;
import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.model.UserModel;
import com.example.oms.repository.UserRepo;
import com.example.oms.security.JWTutils;
import com.example.oms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class UserService_impl implements UserService {
    @Autowired
    UserRepo userRepo;
    @Autowired
    JWTutils jwTutils;

    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Override
    public SignUpResponseDTO createUser(UserModel user) {
        UserModel userModel = new UserModel();
        userModel.setName(user.getName());
        userModel.setEmail(user.getEmail());
        userModel.setPassword(passwordEncoder.encode(user.getPassword()));
        userModel.setIs_active(user.isIs_active());
        userModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        userRepo.save(userModel);
        SignUpResponseDTO sign = new SignUpResponseDTO(userModel.getId().toString(), userModel.getName(), userModel.getEmail(), userModel.isIs_active());
        return sign;
    }

    @Override
    public UserModel getUser(UUID id){
        UserModel userModel = userRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return userModel;
    }

    @Override
    public UserModel updateUser(UserModel user){
        UserModel userModel = userRepo.save(user);
        return userModel;
    };

    @Override
    public SuccessMsgDTO deleteUser(UUID id){
        userRepo.deleteById(id);
        return new SuccessMsgDTO("User deleted successfully!");
    }

    @Override
    public UserModel getUserByEmail(String email){
        UserModel userModel = userRepo.getUserByEmail(email);
        return userModel;
    }

    @Override
    public String logIn(LoginDTO loginDTO){
        try{
            Authentication auth =  authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));
            auth.getPrincipal();
            return jwTutils.buildToken(loginDTO);
        }catch (NullPointerException exception){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Incorrect Email");
        }
    }

}

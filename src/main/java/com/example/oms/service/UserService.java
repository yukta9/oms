package com.example.oms.service;

import com.example.oms.DTOs.LoginDTO;
import com.example.oms.DTOs.SignUpResponseDTO;
import com.example.oms.DTOs.SuccessMsgDTO;
import com.example.oms.model.UserModel;

import java.util.UUID;

public interface UserService {
    public SignUpResponseDTO createUser(UserModel user);
    public UserModel getUser(UUID id);

    public UserModel updateUser(UserModel user);

    public SuccessMsgDTO deleteUser(UUID id);
    public UserModel getUserByEmail(String email);

    public String logIn(LoginDTO loginDTO);

}

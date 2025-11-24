package com.example.oms.repository;

import com.example.oms.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepo extends JpaRepository<UserModel, UUID> {

    public UserModel getUserByEmail(String email);
}

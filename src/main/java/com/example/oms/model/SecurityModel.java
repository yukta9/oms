package com.example.oms.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class SecurityModel implements UserDetails {
    @Autowired
    UserModel userModel;

    public SecurityModel(){};
    public SecurityModel(UserModel userModel){
        this.userModel = userModel;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    public UserModel getUserModel(){
        return this.userModel;
    }

    @Override
    public String getPassword() {
        return userModel.getPassword();
    }

    @Override
    public String getUsername() {
        return userModel.getEmail();
    }
}

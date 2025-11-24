package com.example.oms.DTOs;

public class SignUpResponseDTO {
    private String id, name, email;
    private boolean is_active;

    public SignUpResponseDTO(){};
    public SignUpResponseDTO(String id, String name, String email, boolean is_active){
        this.id = id;
        this.name = name;
        this.email = email;
        this.is_active = is_active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isIs_active() {
        return is_active;
    }

    public void setIs_active(boolean is_active) {
        this.is_active = is_active;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

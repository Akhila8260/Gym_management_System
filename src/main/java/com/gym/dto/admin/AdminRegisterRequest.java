package com.gym.dto.admin;

import lombok.Data;

@Data
public class AdminRegisterRequest {
    private String name;
    private String email;
    private String password;
    private String phone; 
}
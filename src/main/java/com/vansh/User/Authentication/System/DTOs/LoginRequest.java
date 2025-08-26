package com.vansh.User.Authentication.System.DTOs;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}

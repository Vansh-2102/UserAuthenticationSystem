package com.vansh.User.Authentication.System.Controller;

import com.vansh.User.Authentication.System.DTOs.AuthResponse;
import com.vansh.User.Authentication.System.DTOs.LoginRequest;
import com.vansh.User.Authentication.System.DTOs.RegisterRequest;
import com.vansh.User.Authentication.System.Entity.User;
import com.vansh.User.Authentication.System.Security.JwtUtil;
import com.vansh.User.Authentication.System.Service.UserService;
import io.jsonwebtoken.Jwts;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody RegisterRequest request){
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        User user = userService.getUserByusername(request.getUsername());
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new AuthResponse(token, user.getUsername());
    }

    @GetMapping("/me")
    public User profile(Principal principal){
        return userService.getUserByusername(principal.getName());
    }
}

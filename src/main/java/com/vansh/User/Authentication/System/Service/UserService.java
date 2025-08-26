package com.vansh.User.Authentication.System.Service;

import com.vansh.User.Authentication.System.DTOs.RegisterRequest;
import com.vansh.User.Authentication.System.Entity.User;
import com.vansh.User.Authentication.System.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(RegisterRequest request){
        if(userRepository.existsByUsername(request.getUsername())|| userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Username or Email is already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        return userRepository.save(user);
    }

    public User getUserByusername(String username){

        return userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User is not present"));
    }
}

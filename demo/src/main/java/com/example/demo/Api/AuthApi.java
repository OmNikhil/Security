package com.example.demo.Api;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Services.UserService;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class AuthApi {
    UserService userService;
    BCryptPasswordEncoder encoder;

    public AuthApi(UserService userService, BCryptPasswordEncoder encoder) {
        this.userService = userService;
        this.encoder = encoder;
    }

    @PostMapping("/signup")
    public User postSignUp(
        @RequestBody User user
    ) {
        // Encrypt the password before saving
        // user.setPassword(encoder.encode(user.getPassword()));
        // // Perform signup logic
        // if (user.getFirstName() == null || user.getLastName() == null ||
        //     user.getEmail() == null || user.getPassword() == null) {
        //     throw new RuntimeException("All fields are required");
        // }
        // if (user.getFirstName().length() > 20 || user.getLastName().length() > 20) {
        //     throw new RuntimeException("First and last names must be at most 20 characters");
        // }
        // if (user.getEmail().length() > 50) {
        //     throw new RuntimeException("Email must be at most 50 characters");
        // }


        return userService.signup(user);
    }

    @PostMapping("/login")
    public User postLogin(@RequestBody User user) {
        // Check if email and password are provided
        if (user.getEmail() == null || user.getPassword() == null) {
            throw new RuntimeException("Email and password are required");
        }
        return user; 
        
    }
    
    
}

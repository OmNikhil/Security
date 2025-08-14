package com.example.demo.Services;

import java.util.regex.Pattern;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepo;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final BCryptPasswordEncoder encoder;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    public UserService(UserRepo userRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    public User signup(User user) {
        // Basic null checks
        if (user.getEmail() == null || user.getPassword() == null) {
            throw new RuntimeException("Email and password are required");
        }

        // Name checks
        if (user.getFirstName() == null || user.getFirstName().isEmpty()) {
            throw new RuntimeException("First name cannot be empty");
        }
        if (user.getFirstName().length() > 20) {
            throw new RuntimeException("First name must be at most 20 characters");
        }

        if (user.getLastName() == null || user.getLastName().isEmpty()) {
            throw new RuntimeException("Last name cannot be empty");
        }
        if (user.getLastName().length() > 20) {
            throw new RuntimeException("Last name must be at most 20 characters");
        }

        // Email checks
        if (user.getEmail().length() > 50) {
            throw new RuntimeException("Email must be at most 50 characters");
        }

        if (!EMAIL_PATTERN.matcher(user.getEmail()).matches()) {
            throw new RuntimeException("Email format is invalid");
        }

        // Password checks
        if (user.getPassword().isEmpty()) {
            throw new RuntimeException("Password cannot be empty");
        }
        if (user.getPassword().length() < 6) {
            throw new RuntimeException("Password must be at least 6 characters");
        }

    
        if (user.getMobile() == null || user.getMobile().isEmpty()) {
            throw new RuntimeException("Mobile number is required");
        }
        if (user.getMobile().length() != 10 || !user.getMobile().matches("\\d+")) {
            throw new RuntimeException("Mobile number must be exactly 10 digits");
        }
        

        // Encrypt password before saving

        return userRepo.save(user);
    }


    

    public User login(String email ) {
        
        User user = userRepo.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // Return the user object on successful login
        return user;
    }




    //     // Validate email format
    //     if (!EMAIL_PATTERN.matcher(email).matches()) {
    //         throw new RuntimeException("Email format is invalid");
    //     }

    //     // Find user by email
    //     User user = userRepo.findByEmail(email);
    //     if (user == null) {
    //         throw new RuntimeException("User not found");
    //     }

    //     // Check password
    //     if (!encoder.matches(password, user.getPassword())) {
    //         throw new RuntimeException("Invalid password");
    //     }

    //     return user; // Return the user object on successful login
    // }

    // public User getUserByEmail(String email) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'getUserByEmail'");
    // }

     
}

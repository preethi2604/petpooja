package com.petpuja.service;

import com.petpuja.model.User;
import com.petpuja.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // REGEX:
    // Only alphabets + numbers allowed before @gmail.com
    // @gmail.com is mandatory
    private static final String EMAIL_REGEX =
             "^[a-zA-Z0-9]+@gmail\\.com$";


    private static final Pattern pattern =
            Pattern.compile(EMAIL_REGEX);

    // EMAIL VALIDATION METHOD
    private boolean isValidGmail(String email) {

        return pattern.matcher(email).matches();
    }

    // REGISTER
    public String register(User user) {

        // Validate Gmail
        if (!isValidGmail(user.getEmail())) {

            return "Invalid Gmail Format";

        } else if (userRepository.findByEmail(user.getEmail()).isPresent()) {

            return "Email already existed";
            
        }

        userRepository.save(user);

        return "User Registered Successfully";
    }

    // LOGIN
    public String login(String email, String password) {

        // Validate Gmail
        if (!isValidGmail(email)) {

            return "Invalid Gmail Format";
        }

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user != null &&
                user.getPassword().equals(password)) {

            return "Login Successful";
        }

        return "Invalid Credentials";
    }

    // LOGOUT
    public String logout() {

        return "Logout Successful";
    }

    // FORGOT PASSWORD
    public String forgotPassword(String email,
                                 String newPassword) {

        // Validate Gmail
        if (!isValidGmail(email)) {

            return "Invalid Gmail Format";
        }

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if(user == null) {

            return "User Not Found";
        }

        user.setPassword(newPassword);

        userRepository.save(user);

        return "Password Updated Successfully";
    }
}
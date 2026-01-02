package com.nexusmart.in.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nexusmart.in.userentity.User;
import com.nexusmart.in.userrepository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

     public String registerUser(User user) {
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        repository.save(user);
        return "User Registered Successfully";
    }

   public String verifyUser(User user) {
        User existingUser = repository.findByUsername(user.getUsername()).orElse(null);
        if (existingUser != null && passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return "Login Successful!";            
        }
        return "Invalid Credentials!";
    }
}

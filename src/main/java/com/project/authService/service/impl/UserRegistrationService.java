package com.project.authService.service.impl;

import com.project.authService.dto.AuthRequest;
import com.project.authService.exception.UserException;
import com.project.authService.model.Role;
import com.project.authService.model.Users;
import com.project.authService.repository.RoleRepo;
import com.project.authService.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRegistrationService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepo roleRepo;

    public String saveUser(AuthRequest authRequest){
        try{
            if(userRepo.findByUsername(authRequest.getUsername()).isPresent()) {
                throw new UserException("Username already exists");
            }
            Users user = new Users();
            user.setPassword(passwordEncoder.encode(authRequest.getPassword()));
            user.setUsername(authRequest.getUsername());
            Role userRole = roleRepo.findByName("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("ROLE_USER not found"));

            user.getRoles().add(userRole);
            userRepo.save(user);
            return "User Registration Successful";
        }catch(Exception e){
            throw new UserException(e.getMessage());
        }
    }
}

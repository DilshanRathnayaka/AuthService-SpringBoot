package com.project.authService.controller;

import com.project.authService.dto.AuthRequest;
import com.project.authService.service.impl.CustomUserDetailsService;
import com.project.authService.service.impl.UserRegistrationService;
import com.project.authService.util.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("api/auth/")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;
    private final UserRegistrationService userService;
    private final CustomUserDetailsService customUserDetailsService;

    @PostMapping("authenticate")
    public ResponseEntity<?> generateToken(@RequestBody AuthRequest authRequest) {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(authRequest.getUsername());
           String token = jwtUtil.generateToken(userDetails);
           return ResponseEntity.ok(token);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid username or password"));
        }
    }

    @PostMapping("signup")
    public ResponseEntity<?> signup(@RequestBody AuthRequest authRequest) {
        return new ResponseEntity<>(userService.saveUser(authRequest), HttpStatus.OK);
    }
}

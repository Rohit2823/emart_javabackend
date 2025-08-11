package com.example.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import com.example.config.JwtUtils;
import com.example.dtos.AuthRequest;
import com.example.dtos.AuthResponse;
import com.example.dtos.RegisterRequest;
import com.example.model.User;
import com.example.repositories.UserRepository;
import com.example.services.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authManager;
    
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        userService.register(request);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        final String token = jwtUtils.generateToken((UserDetails) auth.getPrincipal());
        System.out.println("Token is generated : " + token);
        AuthResponse res = new AuthResponse();
        User user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        res.setToken(token);
        res.setUsername(request.getUsername());
        res.setEmail(user.getEmail());
        res.setLoyalty(user.isLoyalty());
        res.setLoyaltyPoints(user.getLoyaltyPoints());
        res.setPhoneNo(user.getPhoneNo());
        return ResponseEntity.ok(res);
    }
}

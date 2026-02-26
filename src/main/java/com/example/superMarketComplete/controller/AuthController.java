package com.example.superMarketComplete.controller;

import org.springframework.web.bind.annotation.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.example.superMarketComplete.dto.*;
import com.example.superMarketComplete.model.User;
import com.example.superMarketComplete.model.Role;
import com.example.superMarketComplete.repo.UserRepository;
import com.example.superMarketComplete.repo.RoleRepository;
import com.example.superMarketComplete.security.JwtUtils;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired AuthenticationManager authManager;
    @Autowired JwtUtils jwtUtils;
    @Autowired UserRepository userRepo;
    @Autowired RoleRepository roleRepo;
    @Autowired PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        String token = jwtUtils.generateToken(req.getUsername());
        return ResponseEntity.ok(new AuthResponse(token, req.getUsername()));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepo.existsByUsername(req.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        if (userRepo.existsByEmail(req.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        String roleName = (req.getRole() != null) ? req.getRole() : "ROLE_BUYER";
        Role role = roleRepo.findByName(roleName).orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRoles(Set.of(role));
        userRepo.save(user);

        return ResponseEntity.ok("User registered successfully");
    }

}

package com.crud.controller;

import com.crud.entity.User;
import com.crud.repository.UserRepo;
import com.crud.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepo userRepo;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.get("userEmail"), loginRequest.get("userPassword")));

        String jwt = jwtUtils.generateJwtToken(authentication);
        
        org.springframework.security.core.userdetails.User userDetails = 
            (org.springframework.security.core.userdetails.User) authentication.getPrincipal();

        return ResponseEntity.ok(Map.of(
            "token", jwt,
            "userEmail", userDetails.getUsername(),
            "roles", userDetails.getAuthorities()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User signUpRequest) {
        if (userRepo.findByUserEmail(signUpRequest.getUserEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error: Email is already taken!"));
        }

        // Create new user's account
        User user = new User();
        user.setUserEmail(signUpRequest.getUserEmail());
        user.setUserPassword(encoder.encode(signUpRequest.getUserPassword()));
        
        // Ensure roles always start with "ROLE_"
        String role = signUpRequest.getRole();
        if (role == null) role = "ROLE_USER";
        user.setRole(role.startsWith("ROLE_") ? role : "ROLE_" + role);

        userRepo.save(user);

        // Generate JWT token automatically upon registration
        String jwt = jwtUtils.generateJwtTokenFromEmail(user.getUserEmail());

        return ResponseEntity.ok(Map.of(
            "message", "User registered successfully!",
            "token", jwt,
            "userEmail", user.getUserEmail(),
            "role", user.getRole()
        ));
    }
}

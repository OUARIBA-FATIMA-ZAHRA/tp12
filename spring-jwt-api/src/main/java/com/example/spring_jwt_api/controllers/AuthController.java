package com.example.spring_jwt_api.controllers;

import com.example.spring_jwt_api.entities.Role;
import com.example.spring_jwt_api.entities.User;
import com.example.spring_jwt_api.jwt.JwtTokenProvider;
import com.example.spring_jwt_api.payload.*;
import com.example.spring_jwt_api.repositories.RoleRepository;
import com.example.spring_jwt_api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtTokenProvider tokenProvider;

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwtToken = tokenProvider.generateJwtToken(authentication);

        User user = userRepository.findByUserName(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(new JwtResponse(
                jwtToken,
                "Bearer",
                user.getUserName(),
                user.getUserId()
        ));
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody SignupRequest signupRequest) {
        if (userRepository.existsByUserName(signupRequest.getUsername())) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Username is already taken"));
        }

        User newUser = new User();
        newUser.setUserName(signupRequest.getUsername());
        newUser.setUserPassword(passwordEncoder.encode(signupRequest.getPassword()));
        newUser.setIsAccountActive(true);

        Set<Role> roles = new HashSet<>();

        if (signupRequest.getRoles() == null || signupRequest.getRoles().isEmpty()) {
            Role userRole = roleRepository.findByRoleName("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Default role not found"));
            roles.add(userRole);
        } else {
            for (String role : signupRequest.getRoles()) {
                Role appRole = roleRepository.findByRoleName("ROLE_" + role.toUpperCase())
                        .orElseThrow(() -> new RuntimeException("Role not found: " + role));
                roles.add(appRole);
            }
        }

        newUser.setUserRoles(new ArrayList<>(roles));
        userRepository.save(newUser);

        return ResponseEntity.ok(new MessageResponse("User registered successfully"));
    }
}
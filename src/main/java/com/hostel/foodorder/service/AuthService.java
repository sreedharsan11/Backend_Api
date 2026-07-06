package com.hostel.foodorder.service;

import com.hostel.foodorder.dto.AuthResponse;
import com.hostel.foodorder.dto.LoginRequest;
import com.hostel.foodorder.dto.RegisterRequest;
import com.hostel.foodorder.entity.User;
import com.hostel.foodorder.exception.BadRequestException;
import com.hostel.foodorder.repository.UserRepository;
import com.hostel.foodorder.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse registerUser(RegisterRequest req) {
        userRepository.findByEmail(req.getEmail()).ifPresent(u -> {
            throw new BadRequestException("Email already taken");
        });

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(req.getRole() != null ? req.getRole() : "USER");
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse loginUser(LoginRequest req) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    req.getEmail(), req.getPassword()
            ));
        } catch (Exception e) {
            throw new BadRequestException("Invalid email or password");
        }
        String token = jwtUtil.generateToken(req.getEmail());
        return new AuthResponse(token);
    }
}
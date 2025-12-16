package com.mrignaini.clothingstore.service;

import com.mrignaini.clothingstore.dto.LoginRequest;
import com.mrignaini.clothingstore.dto.RegisterRequest;
import com.mrignaini.clothingstore.entity.User;
import com.mrignaini.clothingstore.enums.Role;
import com.mrignaini.clothingstore.exception.BadRequestException;
import com.mrignaini.clothingstore.exception.UnauthorizedException;
import com.mrignaini.clothingstore.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection (recommended by Spring)
    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ===================== REGISTER =====================
    public void register(RegisterRequest request) {

        // 1. Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        // 2. Create new User entity
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // 3. Encrypt password before saving
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // 4. Assign default role
        user.setRole(Role.CUSTOMER);

        // 5. Save user to DB
        userRepository.save(user);
    }

    // ===================== LOGIN =====================
    public void login(LoginRequest request) {

        // 1. Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UnauthorizedException("Invalid credentials")
                );

        // 2. Match raw password with encrypted password
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {
            throw new UnauthorizedException("Invalid credentials");
        }

        // 3. Login successful
        // (JWT will be added here later)
    }
}

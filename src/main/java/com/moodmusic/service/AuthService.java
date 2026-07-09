package com.moodmusic.service;

import com.moodmusic.model.User;
import com.moodmusic.repository.UserRepository;
import com.moodmusic.security.JwtTokenUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtTokenUtil jwtTokenUtil;

    public AuthService (
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder,
            JwtTokenUtil jwtTokenUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    // Register User
    public void register(String email, String password) {

        // Check if user already exists
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("User already exists with email: " + email);
        }

        User user = new User();
        user.setEmail(email);
        // user.setPasswordHash(passwordEncoder.encode(password));

        String encodedPassword = passwordEncoder.encode(password);

        System.out.println("RAW PASSWORD: " + password);
        System.out.println("ENCODED PASSWORD: " + encodedPassword);

        user.setPasswordHash(encodedPassword);

        System.out.println("USER PASSWORD HASH BEFORE SAVE: " + user.getPasswordHash());

        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);
    }

    // Validate Login (No JWT Yet)
    public String login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Invalid email or password")
            );
            
            if (!passwordEncoder.matches(password, user.getPasswordHash())) {
                throw new RuntimeException("Invalid email or password");
            }

            return jwtTokenUtil.generateToken(user);
    }
}

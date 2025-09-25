package com.training.fin_zametki.services;

import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.auth.AuthResponse;
import com.training.fin_zametki.models.dto.auth.LoginRequest;
import com.training.fin_zametki.models.dto.auth.RegisterRequest;
import com.training.fin_zametki.models.dto.user.UpdateUserRequest;
import com.training.fin_zametki.models.dto.user.UserDTO;
import com.training.fin_zametki.repositories.UserRepository;
import com.training.fin_zametki.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;


    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;

    }

    public List<User> findAll() {
        return this.userRepository.findAll();
    }

    public User register(RegisterRequest  registerRequest) {
       if (userRepository.existsByEmail(registerRequest.getEmail())) {
           throw new RuntimeException("Email already exists");

       }
       User user = User.builder()
               .fullName(registerRequest.getUsername())
               .email(registerRequest.getEmail())
               .passwordHash(passwordEncoder.encode(registerRequest.getPassword()))
               .createdAt(new Timestamp(System.currentTimeMillis()))
               .build();
        return userRepository.save(user);
    }

    public AuthResponse login(LoginRequest loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid password");
        }
        String token = jwtTokenProvider.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getEmail(),
                        user.getPasswordHash(),
                        new ArrayList<>()
                )
        );
        return new AuthResponse(token);
    }


    public User getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("user not found"));

    }

    public User updateUser(Authentication authentication, UpdateUserRequest updateUserRequest) {

        User user = getCurrentUser(authentication);
        if(updateUserRequest.getFullname() != null) {
            user.setFullName(updateUserRequest.getFullname());
        }
        if(updateUserRequest.getPassword() != null) {
            user.setPasswordHash(passwordEncoder.encode(updateUserRequest.getPassword()));
        }

        return userRepository.save(user);

    }

    public void deleteUser(Authentication authentication) {
        User user = getCurrentUser(authentication);
        userRepository.delete(user);
    }


}

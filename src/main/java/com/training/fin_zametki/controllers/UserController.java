package com.training.fin_zametki.controllers;


import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.auth.AuthResponse;
import com.training.fin_zametki.models.dto.auth.LoginRequest;
import com.training.fin_zametki.models.dto.auth.RegisterRequest;
import com.training.fin_zametki.models.dto.user.UpdateUserRequest;
import com.training.fin_zametki.models.dto.user.UserDTO;
import com.training.fin_zametki.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }


    //регистрация
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody RegisterRequest registerRequest) {

        return ResponseEntity.ok(this.userService.register(registerRequest));
    }

    // логин
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(this.userService.login(loginRequest));
    }

    //данные текущего пользователя
    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(Authentication authentication) {
        // userId = достать из принципал ( или токен )
        return ResponseEntity.ok(this.userService.getCurrentUser(authentication));
    }

    // обновление
    @PutMapping("/update")
    public ResponseEntity<User> updateCurrentUser(
            @RequestBody UpdateUserRequest request,
            Authentication authentication
            ) {
        return ResponseEntity.ok(userService.updateUser(authentication,request));

    }
    // удаление
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteCurrentUser(Authentication authentication) {
        userService.deleteUser(authentication);
        return ResponseEntity.noContent().build();
    }





}

package com.training.fin_zametki.services;

import com.training.fin_zametki.exceptionHandler.ResourceNotFoundException;
import com.training.fin_zametki.mapper.UserMapper;
import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.user.UserDTO;
import com.training.fin_zametki.models.dto.user.UserRequest;
import com.training.fin_zametki.models.dto.user.UserResponse;
import com.training.fin_zametki.repositories.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.List;

import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserService { //implements UserServiceImpl {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public List<UserResponse> findAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findUsersById(id)
                .orElseThrow(() -> new
                        ResourceNotFoundException("user id= " + id + " not found"));
        return userMapper.toResponse(user);
    }

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        User user = userMapper.toEntity(userRequest);
        user.setCreatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Transactional
    public UserResponse updateUser(Long id,UserRequest userRequest) {
        User user = userRepository.findUsersById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user id= " + id + " not found"));
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setCurrency(userRequest.getCurrency());

        User updatedUser = userRepository.save(user);
        return userMapper.toResponse(updatedUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        if(!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("user id= " + id + " not found");
        }
        userRepository.deleteById(id);

    }

}

package com.training.fin_zametki.services;

import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.auth.AuthResponse;
import com.training.fin_zametki.models.dto.auth.LoginRequest;
import com.training.fin_zametki.models.dto.auth.RegisterRequest;
import com.training.fin_zametki.models.dto.security.JwtAuthenticationDto;
import com.training.fin_zametki.models.dto.security.RefreshTokenDto;
import com.training.fin_zametki.models.dto.security.UserCredentialsDto;
import com.training.fin_zametki.models.dto.user.UpdateUserRequest;
import com.training.fin_zametki.models.dto.user.UserDTO;
import com.training.fin_zametki.repositories.UserRepository;
import com.training.fin_zametki.security.JwtService;
import com.training.fin_zametki.services.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.naming.AuthenticationException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserService implements UserServiceImpl {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    //private final JwtTokenProvider jwtTokenProvider;


//    @Autowired
//    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
//        this.userRepository = userRepository;
//        this.passwordEncoder = passwordEncoder;
//        this.jwtTokenProvider = jwtTokenProvider;
//
//    }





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

//    public AuthResponse login(LoginRequest loginRequest) {
//
//        User user = userRepository.findByEmail(loginRequest.getEmail())
//                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
//
//        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash())) {
//            throw new RuntimeException("Invalid password");
//        }
//        String token = jwtTokenProvider.generateToken(
//                new org.springframework.security.core.userdetails.User(
//                        user.getEmail(),
//                        user.getPasswordHash(),
//                        new ArrayList<>()
//                )
//        );
//        return new AuthResponse(token);
//    }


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


    @Override
    public JwtAuthenticationDto singIn(UserCredentialsDto userCredentialsDto) throws AuthenticationException {
        User user = findByCredentials(userCredentialsDto);
        return jwtService.generateAuthToken(user.getEmail());

    }

    private User findByCredentials(UserCredentialsDto userCredentialsDto) throws AuthenticationException {
        Optional<User> optionalUser = userRepository.findByEmail(userCredentialsDto.getEmail());
        if(optionalUser.isPresent()) {
            User user = optionalUser.get();
            if(passwordEncoder.matches(userCredentialsDto.getPassword(), user.getPasswordHash())) {
                return user;
            }

        }
        throw new AuthenticationException("Email or password is not correct");
    }

    @Override
    public JwtAuthenticationDto refreshToken(RefreshTokenDto refreshTokenDto) throws Exception {
        String refreshToken = refreshTokenDto.getRefreshToken();
        if (refreshToken != null && jwtService.validateJwtToken(refreshToken)) {
            User user = findByEmail(jwtService.getEmailFromJwtToken(refreshToken));
            return jwtService.refreshBaseToken(user.getEmail(), refreshToken);
        }
        throw new AuthenticationException("Invalid refresh token");
    }

    private User findByEmail(String emailFromJwtToken) throws Exception{
        return userRepository.findByEmail(emailFromJwtToken)
                .orElseThrow(() -> new Exception(String.format("User with email %s not found", emailFromJwtToken)));

    }

    @Override
    @Transactional
    public UserDTO getUserByEmail(String email) throws ChangeSetPersister.NotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(ChangeSetPersister.NotFoundException::new);
        return toDto(user);
    }


    @Override
    public UserDTO getUserById(int id) throws ChangeSetPersister.NotFoundException {
        User user = userRepository.findById(id)
                .orElseThrow(ChangeSetPersister.NotFoundException::new);
        return toDto(user);
    }

    @Override
    public String addUser(UserDTO userDTO,String rawPassword) {
        User user = toEntity(userDTO);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        userRepository.save(user);
        return "User added";
    }

    private UserDTO toDto(User user) {
        if (user == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getFullName()); // fullName → username
        dto.setEmail(user.getEmail());
        return dto;
    }

    private User toEntity(UserDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setId(dto.getId());
        user.setFullName(dto.getUsername()); // username → fullName
        user.setEmail(dto.getEmail());
        // passwordHash и createdAt оставляем пустыми или заполняем при добавлении
        return user;
    }
}

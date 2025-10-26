package com.training.fin_zametki.services.impl;

import com.training.fin_zametki.models.dto.security.JwtAuthenticationDto;
import com.training.fin_zametki.models.dto.security.RefreshTokenDto;
import com.training.fin_zametki.models.dto.security.UserCredentialsDto;
import com.training.fin_zametki.models.dto.user.UserDTO;
import org.springframework.data.crossstore.ChangeSet;
import org.springframework.data.crossstore.ChangeSetPersister;

import javax.naming.AuthenticationException;

public interface UserServiceImpl {
    JwtAuthenticationDto singIn(UserCredentialsDto userCredentialsDto) throws AuthenticationException;
    JwtAuthenticationDto refreshToken(RefreshTokenDto refreshTokenDto) throws Exception;
    UserDTO getUserByEmail(String email) throws ChangeSetPersister.NotFoundException;
    UserDTO getUserById(int id) throws ChangeSetPersister.NotFoundException;
    String addUser(UserDTO userDTO, String rawPassword);

}

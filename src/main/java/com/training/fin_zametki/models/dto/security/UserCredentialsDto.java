package com.training.fin_zametki.models.dto.security;

import lombok.Data;

@Data
public class UserCredentialsDto {
    private String email;
    private String password;
}

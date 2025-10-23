package com.training.fin_zametki.models.dto.security;

import lombok.Data;

@Data
public class JwtAuthenticationDto {

    private String jwtToken;
    private String jwtRefreshToken;
}

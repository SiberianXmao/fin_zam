package com.training.fin_zametki.models.dto.user;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String currency;
}
package com.training.fin_zametki.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "person")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "full_name")
    @NotEmpty
    private String fullName;

    @Column(name = "email",unique = true)
    @NotEmpty
    @Email
    private String email;

    @Column(name = "password_hash")
    @NotEmpty
    private String passwordHash;

    @Column(name = "created_at")
    @NotEmpty
    private Timestamp createdAt;

    @OneToMany(mappedBy = "user")
    private List<Transaction> transactions = new ArrayList<>();



}

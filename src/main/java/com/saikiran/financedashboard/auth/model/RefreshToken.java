package com.saikiran.financedashboard.auth.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Data
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔹 Link to user
    private String username;

    // 🔹 Actual refresh token
    @Column(unique = true, nullable = false)
    private String token;

    // 🔹 Expiry time
    private Instant expiryDate;

    // 🔹 To support logout / revoke
    private boolean revoked = false;
}
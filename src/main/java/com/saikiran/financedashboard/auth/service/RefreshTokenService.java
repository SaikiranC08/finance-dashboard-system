package com.saikiran.financedashboard.auth.service;

import com.saikiran.financedashboard.auth.model.RefreshToken;
import com.saikiran.financedashboard.auth.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    //  Create new refresh token
    public RefreshToken createRefreshToken(String username) {

        RefreshToken token = new RefreshToken();
        token.setUsername(username);

        // random unique token
        token.setToken(UUID.randomUUID().toString());

        // expiry (e.g. 7 days)
        token.setExpiryDate(Instant.now().plusSeconds(7 * 24 * 60 * 60));

        return repository.save(token);
    }

    //  Validate refresh token
    public RefreshToken verifyToken(String token) {

        RefreshToken refreshToken = repository.findByToken(token)
                                              .orElseThrow(() -> new RuntimeException("Token not found"));

        if (refreshToken.isRevoked()) {
            throw new RuntimeException("Token revoked");
        }

        if (refreshToken.getExpiryDate().isBefore(Instant.now())) {
            repository.delete(refreshToken);
            throw new RuntimeException("Token expired");
        }

        return refreshToken;
    }

    //  Delete old tokens (logout)
    @Transactional
    public void deleteByUsername(String username) {
        repository.deleteByUsername(username);
    }
}
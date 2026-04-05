package com.saikiran.financedashboard.auth.controller;

import com.saikiran.financedashboard.auth.model.RefreshToken;
import com.saikiran.financedashboard.auth.model.User;
import com.saikiran.financedashboard.auth.repository.UserRepository;
import com.saikiran.financedashboard.auth.requestdto.RefreshRequest;
import com.saikiran.financedashboard.auth.responsedto.AuthResponse;
import com.saikiran.financedashboard.auth.service.CustomUserDetailsService;
import com.saikiran.financedashboard.auth.service.JWTService;
import com.saikiran.financedashboard.auth.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final JWTService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final CustomUserDetailsService customUserDetailsService;
    private final UserRepository userRepository;

    //  Refresh endpoint
    @PostMapping("/refresh")
    public AuthResponse refreshToken(@RequestBody RefreshRequest request) {

        // 1. Validate refresh token from DB
        RefreshToken refreshToken =
                refreshTokenService.verifyToken(request.getRefreshToken());

        String username = refreshToken.getUsername();

        User user = userRepository.findByUsername(username)
                                  .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Generate new access token
        String newAccessToken = jwtService.generateToken(user);

        // 3. (Optional) rotate refresh token
        refreshTokenService.deleteByUsername(username);
        RefreshToken newRefreshToken =
                refreshTokenService.createRefreshToken(username);

        return new AuthResponse(newAccessToken, newRefreshToken.getToken());
    }
}
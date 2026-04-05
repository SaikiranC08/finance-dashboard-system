package com.saikiran.financedashboard.auth.service;


import com.saikiran.financedashboard.auth.mapper.UserMapper;
import com.saikiran.financedashboard.auth.model.RefreshToken;
import com.saikiran.financedashboard.auth.model.User;
import com.saikiran.financedashboard.auth.repository.UserRepository;
import com.saikiran.financedashboard.auth.responsedto.AuthResponse;
import com.saikiran.financedashboard.auth.responsedto.RegisterResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private UserMapper userMapper;
    private AuthenticationManager authenticationManager;
    private JWTService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    public RegisterResponse registerUser(User user){

        //  encode password
        user.setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    //for login
    public AuthResponse verify(User user) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );

        if (authentication.isAuthenticated()) {

            //  fetch DB user
            User dbUser = userRepository.findByUsername(user.getUsername())
                                        .orElseThrow(() -> new RuntimeException("User not found"));

            //  generate access token
            String accessToken = jwtService.generateToken(dbUser);

            //  create refresh token (store in DB)
            RefreshToken refreshToken =
                    refreshTokenService.createRefreshToken(dbUser.getUsername());

            //  return both
            return new AuthResponse(accessToken, refreshToken.getToken());
        }

        throw new RuntimeException("Invalid credentials");
    }
}

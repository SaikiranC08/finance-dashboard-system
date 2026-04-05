package com.saikiran.financedashboard.auth.mapper;

import com.saikiran.financedashboard.auth.model.Role;
import com.saikiran.financedashboard.auth.requestdto.RegisterRequest;
import com.saikiran.financedashboard.auth.model.User;
import com.saikiran.financedashboard.auth.responsedto.RegisterResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper modelMapper;

    // 🔹 Request → Entity
    public User toEntity(RegisterRequest request) {
        User user = modelMapper.map(request, User.class);
        user.setRole(Role.VIEWER);
        return user;
    }

    // 🔹 Entity → Response
    public RegisterResponse toResponse(User user) {
        return modelMapper.map(user, RegisterResponse.class);
    }
}
package com.ra.mapper;

import com.ra.dto.UserRegisterRequest;
import com.ra.dto.UserResponse;
import com.ra.model.Role;
import com.ra.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toModel(UserRegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setRole(Role.USER);
        return user;
    }

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        return response;
    }
}

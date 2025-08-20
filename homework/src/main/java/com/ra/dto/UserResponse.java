package com.ra.dto;

import com.ra.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private Long id;
    private String username;
    private String phone;
    private Role role;
}

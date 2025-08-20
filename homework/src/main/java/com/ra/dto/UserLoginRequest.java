package com.ra.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginRequest {
    @NotBlank(message = "không được để trống")
    private String username;

    @NotBlank(message = "không được để trống")
    private String password;
}

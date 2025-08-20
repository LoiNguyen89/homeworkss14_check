package com.ra.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterRequest {
    @NotBlank(message = "không được để trống")
    private String username;

    @NotBlank(message = "không được để trống")
    private String password;

    @NotBlank(message = "không được để trống")
    private String phone;
}

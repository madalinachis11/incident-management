package com.example.incident_management.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank
    public String email;

    @NotBlank
    public String password;
}

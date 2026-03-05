package com.example.incident_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CreateUserRequest {

    @Email
    @NotBlank
    public String email;

    @NotBlank
    public String name;
}

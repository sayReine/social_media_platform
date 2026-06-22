package com.example.SocialMedia.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateAuthorRequest {

    @NotBlank
    @Size(min = 5, message = "Full name must be at least 5 characters")
    private String fullName;

    @NotBlank(message = "Username cannot be blank")
    private String username;

    @NotBlank
    @Email(message = "Email must be valid")
    private String email;
}
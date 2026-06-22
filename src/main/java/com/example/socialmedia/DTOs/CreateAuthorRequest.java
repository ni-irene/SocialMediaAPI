package com.example.socialmedia.DTOs;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateAuthorRequest {

    @NotBlank
    @Size(min = 5, message = "Full name must contain at least 5 characters")
    private String fullName;

    @NotBlank(message = "Username cannot be blank")
    private String username;

    @NotBlank
    @Email(message = "Email must be valid")
    private String email;
}

package com.example.socialmedia.DTOs;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UpdateAuthorRequest {

    @Size(min = 5, message = "Full name must contain at least 5 characters")
    private String fullName;

    private String username;

    @Email(message = "Email must be valid")
    private String email;

    private String bio;
}

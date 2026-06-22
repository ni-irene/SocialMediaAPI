package com.example.socialmedia.DTOs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class AuthorResponse {
    private String message;
    private String fullName;
    private String username;
    private String email;
    private LocalDateTime createdAt;
}

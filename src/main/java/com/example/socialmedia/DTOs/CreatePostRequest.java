package com.example.socialmedia.DTOs;

import com.example.socialmedia.model.Post.Visibility;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreatePostRequest {

    @NotBlank
    @Size(min = 10, max = 100, message = "Title must be between 10 and 100 characters")
    private String title;

    @NotBlank
    @Size(min = 50, max = 2000, message = "Content must be between 50 and 2000 characters")
    private String content;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    @NotNull(message = "Visibility must not be null")
    private Visibility visibility;
}

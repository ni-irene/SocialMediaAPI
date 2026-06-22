package com.example.socialmedia.service;

import com.example.socialmedia.DTOs.*;
import com.example.socialmedia.model.Author;
import com.example.socialmedia.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    // Create a new author
    public AuthorResponse createAuthor(CreateAuthorRequest request) {
        if (authorRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (authorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Author author = new Author();
        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());

        Author saved = authorRepository.save(author);
        return toResponse("Author created successfully", saved);
    }

    // Get author by ID
    public AuthorResponse getById(Long id) {
        Author author = findById(id);
        return toResponse(null, author);
    }

    // Get author by username
    public AuthorResponse getByUsername(String username) {
        Author author = authorRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with username: " + username));
        return toResponse(null, author);
    }

    // Get author by email
    public AuthorResponse getByEmail(String email) {
        Author author = authorRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with email: " + email));
        return toResponse(null, author);
    }

    // Get all authors
    public List<AuthorResponse> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        List<AuthorResponse> responses = new ArrayList<>();
        for (Author author : authors) {
            responses.add(toResponse(null, author));
        }
        return responses;
    }

    // Get authors created between two dates
    public List<AuthorResponse> getAuthorsByPeriod(LocalDateTime start, LocalDateTime end) {
        List<Author> authors = authorRepository.findByCreatedAtBetween(start, end);
        List<AuthorResponse> responses = new ArrayList<>();
        for (Author author : authors) {
            responses.add(toResponse(null, author));
        }
        return responses;
    }

    // Update author profile (name, username, email, bio)
    public AuthorResponse updateAuthor(Long id, UpdateAuthorRequest request) {
        Author author = findById(id);

        if (request.getFullName() != null) {
            author.setFullName(request.getFullName());
        }
        if (request.getUsername() != null) {
            if (!request.getUsername().equals(author.getUsername()) && authorRepository.existsByUsername(request.getUsername())) {
                throw new IllegalArgumentException("Username already exists");
            }
            author.setUsername(request.getUsername());
        }
        if (request.getEmail() != null) {
            if (!request.getEmail().equals(author.getEmail()) && authorRepository.existsByEmail(request.getEmail())) {
                throw new IllegalArgumentException("Email already exists");
            }
            author.setEmail(request.getEmail());
        }
        if (request.getBio() != null) {
            author.setBio(request.getBio());
        }

        Author updated = authorRepository.save(author);
        return toResponse("Author updated successfully", updated);
    }

    // Delete author by ID
    public void deleteAuthor(Long id) {
        findById(id);
        authorRepository.deleteById(id);
    }

    // Shared helper - find author or throw error
    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + id));
    }

    // Convert Author entity to AuthorResponse DTO
    private AuthorResponse toResponse(String message, Author author) {
        AuthorResponse response = new AuthorResponse();
        response.setMessage(message);
        response.setFullName(author.getFullName());
        response.setUsername(author.getUsername());
        response.setEmail(author.getEmail());
        response.setCreatedAt(author.getCreatedAt());
        return response;
    }
}

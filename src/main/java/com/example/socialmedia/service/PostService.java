package com.example.socialmedia.service;

import com.example.socialmedia.DTOs.*;
import com.example.socialmedia.model.Author;
import com.example.socialmedia.model.Post;
import com.example.socialmedia.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final AuthorService authorService;

    // Create a new post
    public PostResponse createPost(CreatePostRequest request) {
        Author author = authorService.findById(request.getAuthorId());

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setVisibility(request.getVisibility());
        post.setCreatedBy(author);

        Post saved = postRepository.save(post);
        return toResponse("Post created successfully", saved);
    }

    // Get all posts
    public List<PostResponse> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        List<PostResponse> responses = new ArrayList<>();
        for (Post post : posts) {
            responses.add(toResponse(null, post));
        }
        return responses;
    }

    // Get post by ID
    public PostResponse getPostById(Long id) {
        Post post = findById(id);
        return toResponse(null, post);
    }

    // Get all posts by a specific author
    public List<PostResponse> getPostsByAuthor(Long authorId) {
        authorService.findById(authorId);
        List<Post> posts = postRepository.findByCreatedById(authorId);
        List<PostResponse> responses = new ArrayList<>();
        for (Post post : posts) {
            responses.add(toResponse(null, post));
        }
        return responses;
    }

    // Update post title and/or content (author cannot be changed)
    public PostResponse updatePost(Long id, UpdatePostRequest request) {
        Post post = findById(id);

        if (request.getTitle() != null) {
            post.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            post.setContent(request.getContent());
        }

        Post updated = postRepository.save(post);
        return toResponse("Post updated successfully", updated);
    }

    // Delete post by ID
    public void deletePostById(Long id) {
        findById(id);
        postRepository.deleteById(id);
    }

    // Delete all posts made by a specific author
    @Transactional
    public void deletePostsByAuthor(Long authorId) {
        authorService.findById(authorId);
        postRepository.deleteByCreatedById(authorId);
    }

    // Get posts created between two dates
    public List<PostResponse> getPostsByPeriod(LocalDateTime start, LocalDateTime end) {
        List<Post> posts = postRepository.findByCreatedAtBetween(start, end);
        List<PostResponse> responses = new ArrayList<>();
        for (Post post : posts) {
            responses.add(toResponse(null, post));
        }
        return responses;
    }

    // Shared helper - find post or throw error
    private Post findById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found with id: " + id));
    }

    // Convert Post entity to PostResponse DTO
    private PostResponse toResponse(String message, Post post) {
        PostResponse response = new PostResponse();
        response.setMessage(message);
        response.setTitle(post.getTitle());
        response.setContent(post.getContent());
        response.setVisibility(post.getVisibility());
        response.setCreatedAt(post.getCreatedAt());
        response.setCreatedBy(post.getCreatedBy().getFullName());
        return response;
    }
}

package com.example.SocialMedia.service;

import com.example.SocialMedia.dto.CreatePostRequest;
import com.example.SocialMedia.dto.PostResponse;
import com.example.SocialMedia.model.Author;
import com.example.SocialMedia.model.Post;
import com.example.SocialMedia.repository.AuthorRepository;
import com.example.SocialMedia.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;

    public PostService(PostRepository postRepository, AuthorRepository authorRepository) {
        this.postRepository = postRepository;
        this.authorRepository = authorRepository;
    }

    public PostResponse publishPost(CreatePostRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setVisibility(request.getVisibility());
        post.setCreatedBy(author);
        postRepository.save(post);

        return mapToResponse(post, "Post published successfully");
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public List<Post> getPostsByAuthor(Long authorId) {
        return postRepository.findByCreatedById(authorId);
    }

    public PostResponse getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        return mapToResponse(post, "Post retrieved");
    }

    public PostResponse updatePost(Long id, CreatePostRequest request) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        if (request.getTitle() != null) post.setTitle(request.getTitle());
        if (request.getContent() != null) post.setContent(request.getContent());
        postRepository.save(post);
        return mapToResponse(post, "Post updated successfully");
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    public void deletePostsByAuthor(Long authorId) {
        postRepository.deleteByCreatedById(authorId);
    }

    public void deletePostsByPeriod(LocalDateTime from, LocalDateTime to) {
        postRepository.findByCreatedAtBetween(from, to)
                .forEach(post -> postRepository.deleteById(post.getId()));
    }

    private PostResponse mapToResponse(Post post, String message) {
        PostResponse response = new PostResponse();
        response.setMessage(message);
        response.setTitle(post.getTitle());
        response.setContent(post.getContent());
        response.setVisibility(post.getVisibility().name());
        response.setCreatedAt(post.getCreatedAt());
        response.setCreatedBy(post.getCreatedBy().getFullName());
        return response;
    }
}
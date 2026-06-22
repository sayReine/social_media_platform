package com.example.SocialMedia.controller;

import com.example.SocialMedia.dto.CreatePostRequest;
import com.example.SocialMedia.dto.PostResponse;
import com.example.SocialMedia.model.Post;
import com.example.SocialMedia.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<PostResponse> publish(@Valid @RequestBody CreatePostRequest request) {
        return ResponseEntity.ok(postService.publishPost(request));
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAll() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<Post>> getByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(postService.getPostsByAuthor(authorId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PostResponse> update(@PathVariable Long id,
                                               @RequestBody CreatePostRequest request) {
        return ResponseEntity.ok(postService.updatePost(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.ok("Post deleted successfully");
    }

    @DeleteMapping("/author/{authorId}")
    public ResponseEntity<String> deleteByAuthor(@PathVariable Long authorId) {
        postService.deletePostsByAuthor(authorId);
        return ResponseEntity.ok("All posts by author deleted");
    }

    @DeleteMapping("/period")
    public ResponseEntity<String> deleteByPeriod(@RequestParam LocalDateTime from,
                                                 @RequestParam LocalDateTime to) {
        postService.deletePostsByPeriod(from, to);
        return ResponseEntity.ok("Posts in period deleted");
    }
}
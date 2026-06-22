package com.example.SocialMedia.controller;

import com.example.SocialMedia.dto.AuthorResponse;
import com.example.SocialMedia.dto.CreateAuthorRequest;
import com.example.SocialMedia.model.Author;
import com.example.SocialMedia.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> register(@Valid @RequestBody CreateAuthorRequest request) {
        return ResponseEntity.ok(authorService.registerAuthor(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<AuthorResponse> getByUsername(@PathVariable String username) {
        return ResponseEntity.ok(authorService.getAuthorByUsername(username));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<AuthorResponse> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(authorService.getAuthorByEmail(email));
    }

    @GetMapping
    public ResponseEntity<List<Author>> getAll() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    @GetMapping("/period")
    public ResponseEntity<List<Author>> getByPeriod(@RequestParam LocalDateTime from,
                                                    @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(authorService.getAuthorsByPeriod(from, to));
    }

    @PatchMapping("/{id}/bio")
    public ResponseEntity<AuthorResponse> updateBio(@PathVariable Long id,
                                                    @RequestParam String bio) {
        return ResponseEntity.ok(authorService.updateBio(id, bio));
    }

    @PatchMapping("/{id}/profile")
    public ResponseEntity<AuthorResponse> updateProfile(@PathVariable Long id,
                                                        @RequestBody CreateAuthorRequest request) {
        return ResponseEntity.ok(authorService.updateProfile(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.ok("Author deleted successfully");
    }
}
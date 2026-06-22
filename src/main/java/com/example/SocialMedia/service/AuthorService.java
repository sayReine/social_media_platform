package com.example.SocialMedia.service;

import com.example.SocialMedia.dto.AuthorResponse;
import com.example.SocialMedia.dto.CreateAuthorRequest;
import com.example.SocialMedia.model.Author;
import com.example.SocialMedia.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public AuthorResponse registerAuthor(CreateAuthorRequest request) {
        if (authorRepository.existsByUsername(request.getUsername()))
            throw new RuntimeException("Username already taken");

        Author author = new Author();
        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());
        authorRepository.save(author);

        return mapToResponse(author, "Author registered successfully");
    }

    public AuthorResponse getAuthorById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        return mapToResponse(author, "Author retrieved");
    }

    public AuthorResponse getAuthorByUsername(String username) {
        Author author = authorRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        return mapToResponse(author, "Author retrieved");
    }

    public AuthorResponse getAuthorByEmail(String email) {
        Author author = authorRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        return mapToResponse(author, "Author retrieved");
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public List<Author> getAuthorsByPeriod(LocalDateTime from, LocalDateTime to) {
        return authorRepository.findByCreatedAtBetween(from, to);
    }

    public AuthorResponse updateBio(Long id, String bio) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        author.setBio(bio);
        authorRepository.save(author);
        return mapToResponse(author, "Bio updated successfully");
    }

    public AuthorResponse updateProfile(Long id, CreateAuthorRequest request) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        if (request.getFullName() != null) author.setFullName(request.getFullName());
        if (request.getUsername() != null) author.setUsername(request.getUsername());
        if (request.getEmail() != null) author.setEmail(request.getEmail());
        authorRepository.save(author);
        return mapToResponse(author, "Profile updated successfully");
    }

    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

    private AuthorResponse mapToResponse(Author author, String message) {
        AuthorResponse response = new AuthorResponse();
        response.setMessage(message);
        response.setFullName(author.getFullName());
        response.setUsername(author.getUsername());
        response.setEmail(author.getEmail());
        response.setCreatedAt(author.getCreatedAt());
        return response;
    }
}
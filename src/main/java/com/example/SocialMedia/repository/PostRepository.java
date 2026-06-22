package com.example.SocialMedia.repository;

import com.example.SocialMedia.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByCreatedById(Long authorId);
    List<Post> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    void deleteByCreatedById(Long authorId);
}
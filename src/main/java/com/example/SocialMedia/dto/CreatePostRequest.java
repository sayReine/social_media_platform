package com.example.SocialMedia.dto;

import com.example.SocialMedia.model.Post;
import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class CreatePostRequest {

    @NotBlank
    @Size(min = 10, max = 100)
    private String title;

    @NotBlank
    @Size(min = 50, max = 2000)
    private String content;

    @NotNull
    private Long authorId;

    @NotNull(message = "Visibility must not be null")
    private Post.Visibility visibility;
}
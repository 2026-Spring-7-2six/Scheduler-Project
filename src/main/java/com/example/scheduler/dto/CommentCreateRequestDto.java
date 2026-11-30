package com.example.scheduler.dto;

public record CommentCreateRequestDto (
    String content,
    String author,
    String password
) {}
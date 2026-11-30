package com.example.scheduler.dto;

import java.time.LocalDateTime;

import com.example.scheduler.entity.Comment;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "scheduleId",
    "content",
    "author",
    "createdAt",
    "updatedAt"
})
public record CommentResponseDto (
    Integer id,
    String content,
    String author,
    Integer scheduleId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public CommentResponseDto(Comment comment) {
        this(
            comment.getId(),
            comment.getContent(),
            comment.getAuthor(),
            comment.getScheduleId(),
            comment.getCreatedAt(),
            comment.getUpdatedAt()
        );
    }
}

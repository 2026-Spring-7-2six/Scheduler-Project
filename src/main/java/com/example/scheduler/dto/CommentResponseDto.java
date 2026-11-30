package com.example.scheduler.dto;

import java.time.LocalDateTime;

import com.example.scheduler.entity.Comment;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Getter;

@Getter 
@JsonPropertyOrder({
    "id",
    "scheduleId",
    "content",
    "author",
    "createdAt",
    "updatedAt"
})
public class CommentResponseDto {
    private final Integer id;
    private final String content;
    private final String author;
    private final Integer scheduleId;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;   
    
    public CommentResponseDto(Comment comment) {
        this.id = comment.getId();
        this.content = comment.getContent();
        this.author = comment.getAuthor();
        this.scheduleId = comment.getScheduleId();
        this.createdAt = comment.getCreatedAt();
        this.updatedAt = comment.getUpdatedAt();
    }
}

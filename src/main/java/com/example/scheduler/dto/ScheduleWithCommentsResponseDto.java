package com.example.scheduler.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.example.scheduler.entity.Schedule;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Getter;

@Getter 
@JsonPropertyOrder({
    "id",
    "title",
    "content",
    "author",
    "createdAt",
    "updatedAt",
    "comments"
})
public class ScheduleWithCommentsResponseDto {
    private final Integer id;
    private final String title;
    private final String content;
    private final String author;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt; 
    private final List<CommentResponseDto> comments;
    
    public ScheduleWithCommentsResponseDto(Schedule schedule, List<CommentResponseDto> comments) {
        this.id = schedule.getId();
        this.title = schedule.getTitle();
        this.content = schedule.getContent();
        this.author = schedule.getAuthor();
        this.createdAt = schedule.getCreatedAt();
        this.updatedAt = schedule.getUpdatedAt();
        this.comments = comments;
    }
}

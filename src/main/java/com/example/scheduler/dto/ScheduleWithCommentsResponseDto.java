package com.example.scheduler.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.example.scheduler.entity.Schedule;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "title",
    "content",
    "author",
    "createdAt",
    "updatedAt",
    "comments"
})
public record ScheduleWithCommentsResponseDto (
    Integer id,
    String title,
    String content,
    String author,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    List<CommentResponseDto> comments
) {
    public ScheduleWithCommentsResponseDto(Schedule schedule, List<CommentResponseDto> comments) {
        this (
            schedule.getId(),
            schedule.getTitle(),
            schedule.getContent(),
            schedule.getAuthor(),
            schedule.getCreatedAt(),
            schedule.getUpdatedAt(),
            comments
        );
    }
}

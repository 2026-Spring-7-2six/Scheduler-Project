package com.example.scheduler.dto;

import java.time.LocalDateTime;

import com.example.scheduler.entity.Schedule;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "title",
    "content",
    "author",
    "createdAt",
    "updatedAt"
})
public record ScheduleResponseDto (
    Integer id,
    String title,
    String content,
    String author,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    
    public ScheduleResponseDto(Schedule schedule) {
        this(
            schedule.getId(),
            schedule.getTitle(),
            schedule.getContent(),
            schedule.getAuthor(),
            schedule.getCreatedAt(),
            schedule.getUpdatedAt()
        );
    }
}
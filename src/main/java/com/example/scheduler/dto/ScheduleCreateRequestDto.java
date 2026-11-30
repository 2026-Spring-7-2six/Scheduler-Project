package com.example.scheduler.dto;

public record ScheduleCreateRequestDto (
    String title,
    String content,
    String author,
    String password
) {}
package com.example.scheduler.dto;

public record ScheduleUpdateRequestDto (
    String title,
    String author,
    String password
) {}

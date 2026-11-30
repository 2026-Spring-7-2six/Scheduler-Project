package com.example.scheduler.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor 
public class ScheduleUpdateRequestDto {
    private String title;
    private String author;
    private String password;
}

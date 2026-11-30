package com.example.scheduler.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor 
public class CommentCreateRequestDto {
    private String content;
    private String author;
    private String password;
}

package com.example.scheduler.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scheduler.dto.CommentCreateRequestDto;
import com.example.scheduler.dto.CommentResponseDto;
import com.example.scheduler.service.CommentService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/schedules/{scheduleId}/comments")
@RequiredArgsConstructor 
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentResponseDto> createComment(@PathVariable Integer scheduleId, @RequestBody CommentCreateRequestDto requestDto) {
        CommentResponseDto responseDto = commentService.createComment(requestDto, scheduleId);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }
}

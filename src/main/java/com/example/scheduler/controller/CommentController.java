package com.example.scheduler.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scheduler.dto.CommentCreateRequestDto;
import com.example.scheduler.dto.CommentResponseDto;
import com.example.scheduler.exception.MaxCommentLimitException;
import com.example.scheduler.exception.ScheduleNotFoundException;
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

    @ExceptionHandler(ScheduleNotFoundException.class)
    public ResponseEntity<String> handleScheduleNotFound(ScheduleNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(MaxCommentLimitException.class)
    public ResponseEntity<List<String>> handleMaxCommentLimit(MaxCommentLimitException e) {
        return ResponseEntity.badRequest().body(List.of(e.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<List<String>> handleIllegalArgument(IllegalArgumentException e) {
        String message = (e.getMessage() == null || e.getMessage().isBlank())
                ? "잘못된 요청입니다."
                : e.getMessage();

        return ResponseEntity.badRequest().body(List.of(message));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleReadable(HttpMessageNotReadableException e) {
        return ResponseEntity.badRequest().body("요청 본문(JSON) 형식이 올바르지 않거나 타입이 맞지 않습니다.");
    }
}

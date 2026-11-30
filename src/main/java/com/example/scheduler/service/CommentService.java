package com.example.scheduler.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.dto.CommentCreateRequestDto;
import com.example.scheduler.dto.CommentResponseDto;
import com.example.scheduler.entity.Comment;
import com.example.scheduler.exception.MaxCommentLimitException;
import com.example.scheduler.exception.ScheduleNotFoundException;
import com.example.scheduler.repository.CommentRepository;
import com.example.scheduler.repository.ScheduleRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CommentService {
    private final CommentRepository commentRepository;
    private final ScheduleRepository scheduleRepository;

    @Transactional 
    public CommentResponseDto createComment(CommentCreateRequestDto requestDto, Integer scheduleId) {
        validateComment(requestDto.getContent(),requestDto.getAuthor(), requestDto.getPassword());
        
        if(!scheduleRepository.existsById(scheduleId)) {
            throw new ScheduleNotFoundException("해당 일정이 존재하지 않습니다. ID: " + scheduleId);
        }

        if(commentRepository.countByScheduleId(scheduleId) >= 10) {
            throw new MaxCommentLimitException("댓글은 최대 10개까지만 작성할 수 있습니다.");
        }
        
        Comment comment = new Comment(requestDto.getContent(), requestDto.getAuthor(), requestDto.getPassword(), scheduleId);
        
        return new CommentResponseDto(commentRepository.save(comment));
    }

    private void validateComment(String content, String author, String password) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("댓글 내용은 필수입니다.");
        }
        if (content.length() > 100) {
            throw new IllegalArgumentException("댓글 내용은 100자 이내여야 합니다.");
        }

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("작성자명은 필수입니다.");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("비밀번호는 필수입니다.");
        }
    }
}

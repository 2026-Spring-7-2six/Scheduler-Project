package com.example.scheduler.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.dto.CommentResponseDto;
import com.example.scheduler.dto.ScheduleCreateRequestDto;
import com.example.scheduler.dto.ScheduleDeleteRequestDto;
import com.example.scheduler.dto.ScheduleResponseDto;
import com.example.scheduler.dto.ScheduleUpdateRequestDto;
import com.example.scheduler.dto.ScheduleWithCommentsResponseDto;
import com.example.scheduler.entity.Comment;
import com.example.scheduler.entity.Schedule;
import com.example.scheduler.exception.InvalidPasswordException;
import com.example.scheduler.exception.ScheduleNotFoundException;
import com.example.scheduler.repository.CommentRepository;
import com.example.scheduler.repository.ScheduleRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final CommentRepository commentRepository;

    @Transactional 
    public ScheduleResponseDto createSchedule(ScheduleCreateRequestDto requestDto) {
        validateTitle(requestDto.getTitle());
        validateContent(requestDto.getContent());
        validateAuthor(requestDto.getAuthor());
        validatePasswordInput(requestDto.getPassword());

        Schedule schedule = new Schedule (requestDto.getTitle(), requestDto.getContent(), requestDto.getAuthor(), requestDto.getPassword());
        
        return new ScheduleResponseDto(scheduleRepository.save(schedule));
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponseDto> getSchedules(String author) {
        List<Schedule> schedules = (author != null && !author.isBlank()) ? scheduleRepository.findByAuthorOrderByUpdatedAtDesc(author) : scheduleRepository.findAllByOrderByUpdatedAtDesc();

        return toDtoList(schedules);
    }

    @Transactional(readOnly = true)
    public ScheduleWithCommentsResponseDto getSchedule(Integer id) {
        Schedule schedule = findScheduleById(id);
        List<Comment> comments = commentRepository.findByScheduleIdOrderByUpdatedAtDesc(id);
        List<CommentResponseDto> commentResponseDtos = comments.stream()
                .map(comment -> new CommentResponseDto(comment))
                .toList();
        return new ScheduleWithCommentsResponseDto(schedule, commentResponseDtos);
    }

    @Transactional
    public ScheduleResponseDto updateSchedule(Integer id, ScheduleUpdateRequestDto requestDto) {
        validatePasswordInput(requestDto.getPassword());

        if (requestDto.getTitle() == null && requestDto.getAuthor() == null) {
            throw new IllegalArgumentException("수정할 제목 또는 작성자명을 하나 이상 입력해주세요.");
        }
        if (requestDto.getTitle() != null) {
            validateTitle(requestDto.getTitle());
        }
        if (requestDto.getAuthor() != null) {
            validateAuthor(requestDto.getAuthor());
        }

        Schedule schedule = findScheduleById(id);
        validatePassword(schedule, requestDto.getPassword());

        schedule.update(requestDto.getTitle(), requestDto.getAuthor());
        scheduleRepository.flush();
        return new ScheduleResponseDto(schedule);
    }

    @Transactional
    public void deleteSchedule(Integer id, ScheduleDeleteRequestDto requestDto) {
        validatePasswordInput(requestDto.getPassword());

        Schedule schedule = findScheduleById(id);
        validatePassword(schedule, requestDto.getPassword());

        scheduleRepository.delete(schedule);
        return;
    }

    private List<ScheduleResponseDto> toDtoList(List<Schedule> schedules) {
        return schedules.stream()
                .map(schedule -> new ScheduleResponseDto(schedule))
                .toList();
    }

    private Schedule findScheduleById(Integer id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new ScheduleNotFoundException("해당 일정이 존재하지 않습니다. ID: " + id));
    }

    private void validatePassword(Schedule schedule, String inputPassword) {
        if (!schedule.getPassword().equals(inputPassword)) {
            throw new InvalidPasswordException("비밀번호가 일치하지 않습니다.");
        }
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("제목은 필수입니다.");
        }
        if (title.length() > 30) {
            throw new IllegalArgumentException("제목은 30자 이내여야 합니다.");
        }
    }

    private void validateContent(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("내용은 필수입니다.");
        }
        if (content.length() > 200) {
            throw new IllegalArgumentException("내용은 200자 이내여야 합니다.");
        }
    }

    private void validateAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("작성자명은 필수입니다.");
        }
    }

    private void validatePasswordInput(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("비밀번호는 필수입니다.");
        }
    }
}

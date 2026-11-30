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
        Schedule schedule = findScheduleById(id);
        validatePassword(schedule, requestDto.getPassword());

        schedule.update(requestDto.getTitle(), requestDto.getAuthor());
        scheduleRepository.flush();
        return new ScheduleResponseDto(schedule);
    }

    @Transactional
    public void deleteSchedule(Integer id, ScheduleDeleteRequestDto requestDto) {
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
}

package com.example.scheduler.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.dto.ScheduleCreateRequestDto;
import com.example.scheduler.dto.ScheduleResponseDto;
import com.example.scheduler.entity.Schedule;
import com.example.scheduler.repository.ScheduleRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;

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
    public ScheduleResponseDto getSchedule(Integer id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 일정이 존재하지 않습니다. ID: " + id));
        return new ScheduleResponseDto(schedule);
    }

    private List<ScheduleResponseDto> toDtoList(List<Schedule> schedules) {
        return schedules.stream()
                .map(schedule -> new ScheduleResponseDto(schedule))
                .toList();
    }
}

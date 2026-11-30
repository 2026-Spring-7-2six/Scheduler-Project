package com.example.scheduler.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.scheduler.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {
    List<Schedule> findAllByOrderByUpdatedAtDesc();
    List<Schedule> findByAuthorOrderByUpdatedAtDesc(String author);
    boolean existsById(Integer id);
}
package com.example.scheduler.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.scheduler.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
    int countByScheduleId(Integer scheduleId);
}
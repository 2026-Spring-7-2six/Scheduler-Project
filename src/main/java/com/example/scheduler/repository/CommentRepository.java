package com.example.scheduler.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.scheduler.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
    int countByScheduleId(Integer scheduleId);
    List<Comment> findByScheduleIdOrderByUpdatedAtDesc(Integer scheduleId);
}
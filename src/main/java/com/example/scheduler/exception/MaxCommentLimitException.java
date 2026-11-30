package com.example.scheduler.exception;

public class MaxCommentLimitException extends RuntimeException {
    public MaxCommentLimitException(String message) {
        super(message);
    }
}

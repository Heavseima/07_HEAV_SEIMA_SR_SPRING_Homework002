package org.example.online_learning_platform.util;

import org.example.online_learning_platform.model.response.ApiResponse;
import org.springframework.http.HttpStatus;

import java.time.Instant;

public class ResponseTemplate {
    public static <T> ApiResponse<T> success(T payload, HttpStatus status, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .status(status)
                .message(message)
                .payload(payload)
                .timestamp(Instant.now())
                .build();
    }

    public static <T> ApiResponse<T> success(T payload, String message) {
        return success(payload, HttpStatus.OK, message);
    }

    public static <T> ApiResponse<T> notFound(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .status(HttpStatus.NOT_FOUND)
                .message(message)
                .payload(null)
                .timestamp(Instant.now())
                .build();
    }
}



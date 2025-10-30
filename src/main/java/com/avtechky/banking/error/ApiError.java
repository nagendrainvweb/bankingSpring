package com.avtechky.banking.error;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class ApiError {
    private LocalDateTime timestamp;
    private String message;
    private HttpStatus statusCode;

    public ApiError() {
        this.timestamp = LocalDateTime.now();
    }
    public ApiError(String error, HttpStatus statusCode) {
        this();
        this.message = error;
        this.statusCode = statusCode;
    }
}

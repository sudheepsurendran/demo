package com.example.dempapi.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ApiResponse {
    private String message;
    private String status;
    private LocalDateTime timestamp;
    private Object data;

    public ApiResponse(String message, String status, Object data) {
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now();
        this.data = data;
    }

}

package com.app.oauth_pr.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDTO<T> {
    private boolean success;
    private String message;
    private T data;

//    별도 생성자 정의
    public ApiResponseDTO(String message) {
        this.message = message;
    }

    public ApiResponseDTO(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public static<T> ApiResponseDTO<T> of(String message) {
        return new ApiResponseDTO<>(message);
    }

    public static<T> ApiResponseDTO<T> of(boolean success, String message) {
        return new ApiResponseDTO<>(success, message);
    }

    public static<T> ApiResponseDTO<T> of( boolean success, String message, T data) {
        return new ApiResponseDTO<>(success, message, data);
    }
}

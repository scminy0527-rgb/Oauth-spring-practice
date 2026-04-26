package com.app.oauth_pr.controller;

import com.app.oauth_pr.domain.dto.ApiResponseDTO;
import com.app.oauth_pr.exception.MemberException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomExceptionHandler {
    @ExceptionHandler(MemberException.class)
    public ResponseEntity<ApiResponseDTO> handleMemberException(MemberException e) {
        return ResponseEntity
                .status(e.getStatus())
                .body(ApiResponseDTO.of(e.getMessage()));
    }
}

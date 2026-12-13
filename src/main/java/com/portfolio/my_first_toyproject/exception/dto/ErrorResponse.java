package com.portfolio.my_first_toyproject.exception.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
    private String code; // 예: "VALIDATION_ERROR", "RESOURCE_NOT_FOUND"
    private String message;   // 예: "Validation failed", "Resource not found"
    private String status;    // 예: "BAD_REQUEST", "NOT_FOUND"

    public static ErrorResponse of(String code, String message, String status) {
        return ErrorResponse.builder()
                .code(code)
                .message(message)
                .status(status)
                .build();
    }
    
}

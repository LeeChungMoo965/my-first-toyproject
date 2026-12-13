package com.portfolio.my_first_toyproject.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.portfolio.my_first_toyproject.exception.dto.ErrorResponse;
import com.portfolio.my_first_toyproject.travelcourse.dto.CourseResultResponse;

@RestControllerAdvice
public class GloberExceptionHendler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalException(IllegalArgumentException e) {
        ErrorResponse response = ErrorResponse.of("ILLEGAL_ARGUMENT", e.getMessage(), "BAD_REQUEST");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException e) {
        String errorMessage = e.getBindingResult().getFieldError() != null ? e.getBindingResult().getFieldError().getDefaultMessage() : "Validation failed";
        ErrorResponse response = ErrorResponse.of("VALIDATION_ERROR", errorMessage, "BAD_REQUEST");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}

package com.example.TaskFlow.exception;

import com.example.TaskFlow.model.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleUserNotFound(
            EntityNotFoundException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "not found");
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(SecurityException.class)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleUserNotFound(
            SecurityException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "unauthorized");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseBody
    public ResponseEntity<ErrorResponse> handleRuntimeException(
            RuntimeException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.toString(),
                ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ForbiddenException.class)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleForbiddenException (
            ForbiddenException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "forbidden");
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            fieldErrors.put(
                    error.getField(),
                    error.getDefaultMessage()
            );
        });
        Map<String, Object> response = new HashMap<>();
        response.put("error", "validation failed");
        response.put("fields", fieldErrors);
        return ResponseEntity.badRequest().body(response);
    }
}


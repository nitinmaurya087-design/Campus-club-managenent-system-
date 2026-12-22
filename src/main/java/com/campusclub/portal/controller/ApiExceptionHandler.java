package com.campusclub.portal.controller;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class, MethodArgumentNotValidException.class, ConstraintViolationException.class})
    ResponseEntity<Map<String,String>> handle(Exception exception) {
        String message = exception.getMessage();
        if (exception instanceof MethodArgumentNotValidException invalid && invalid.getBindingResult().getFieldError() != null)
            message = invalid.getBindingResult().getFieldError().getDefaultMessage();
        return ResponseEntity.badRequest().body(Map.of("error", message == null ? "Request could not be completed" : message));
    }
}

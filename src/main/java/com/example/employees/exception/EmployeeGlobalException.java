package com.example.employees.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
@Slf4j
public class EmployeeGlobalException {
    @ExceptionHandler(EmployeeCustomsExceptions.class)
    ResponseEntity<ErrorResponse> notFound(EmployeeCustomsExceptions ex, HttpServletRequest req) {
        log.warn("Not found: {}", ex.getMessage());
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req, List.of(ex.getMessage()));
    }

    @ExceptionHandler(EmployeeBadRequestException.class)
    ResponseEntity<ErrorResponse> badRequest(EmployeeBadRequestException ex, HttpServletRequest req) {
        log.warn("Bad request: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req, List.of(ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErrorResponse> validation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        var details = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getField() + ": " + e.getDefaultMessage()).toList();
        log.warn("Validation error: {}", details);
        return build(HttpStatus.BAD_REQUEST, "Validation error", req, details);
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErrorResponse> generic(Exception ex, HttpServletRequest req) {
        log.error("Unexpected error", ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error", req, List.of(ex.getMessage()));
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus s,String msg,HttpServletRequest req,List<String> d) {
        return ResponseEntity.status(s).body(new ErrorResponse(LocalDateTime.now(),s.value(),msg,req.getRequestURI(),d));
    }

}

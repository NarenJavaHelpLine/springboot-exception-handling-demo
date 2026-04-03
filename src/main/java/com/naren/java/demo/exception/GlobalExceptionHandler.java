package com.naren.java.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<?> handleNotFound(EmployeeNotFoundException ex) {
        return ResponseEntity.status(404)
                .body(new ErrorResponse(  ex.getMessage(),
                        HttpStatus.NOT_FOUND.value(),
                        LocalDateTime.now()));
    }
}

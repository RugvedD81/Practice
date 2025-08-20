package com.practicSpringBoot.Practice.exception;

import com.practicSpringBoot.Practice.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> exceptionHandler(ResourceNotFoundException ex){
        String message=ex.getMessage();
        ApiResponse response= ApiResponse.builder().message(ex.getMessage()).success(true).status(HttpStatus.NOT_FOUND).build();
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

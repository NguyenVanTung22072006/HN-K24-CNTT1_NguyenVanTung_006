package com.example.hnk24cntt1_nguyenvantung_006.exception.advice;

import com.example.hnk24cntt1_nguyenvantung_006.exception.dto.ErrorResponse;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            IllegalArgumentException.class
    )

    public ResponseEntity<ErrorResponse>

    handleIllegalArgumentException(

            IllegalArgumentException ex
    ) {

        ErrorResponse response =

                new ErrorResponse(

                        "INVALID_INPUT",

                        ex.getMessage()
                );



        return ResponseEntity

                .status(
                        HttpStatus.BAD_REQUEST
                )

                .body(
                        response
                );
    }
}
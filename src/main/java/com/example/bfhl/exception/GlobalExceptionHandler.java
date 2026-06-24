package com.example.bfhl.exception;

import org.springframework.http.*;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)

    public ResponseEntity<Map<String,Object>> handle(

            Exception ex

    ) {

        Map<String,Object> response =

                new HashMap<>();

        response.put(

                "is_success",

                false

        );

        response.put(

                "message",

                ex.getMessage()

        );

        return ResponseEntity

                .status(

                        HttpStatus.INTERNAL_SERVER_ERROR

                )

                .body(response);

    }

}
package com.chameleonglobal.chameleonsetpaymentgateway.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ChameleonException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ChameleonException ex) {
        ErrorResponse error = new ErrorResponse(ex.getHttpStatusCode(),
                LocalDateTime.now(),
                ex.getMessage(),
                "");

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

}
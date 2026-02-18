package com.chameleonglobal.chameleonsetpaymentgateway.exception;

import lombok.*;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ErrorResponse {
    private HttpStatusCode statusCode;
    private LocalDateTime timestamp;
    private String message;
    private String details;

    public ErrorResponse(String message, String details, HttpStatusCode statusCode) {
        this.message = message;
        this.details = details;
        this.timestamp = LocalDateTime.now();
        this.statusCode = statusCode;
    }
}
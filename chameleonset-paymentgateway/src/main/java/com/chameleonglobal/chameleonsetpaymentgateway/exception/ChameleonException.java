package com.chameleonglobal.chameleonsetpaymentgateway.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChameleonException extends RuntimeException {
    private HttpStatusCode httpStatusCode;
    private String message;

    public ChameleonException(String msg) {
        super(msg);
        this.message = msg;
    }

}

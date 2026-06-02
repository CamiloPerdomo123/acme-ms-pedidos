package com.acme.pedidos.infrastructure.adapter.out.soap;

import org.springframework.http.HttpStatus;

public class SoapGatewayException extends RuntimeException {

    private final HttpStatus httpStatus;
    private final String code;

    public SoapGatewayException(String message, String code, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
        this.code = code;
    }

    public SoapGatewayException(String message, String code, HttpStatus httpStatus, Throwable cause) {
        super(message, cause);
        this.httpStatus = httpStatus;
        this.code = code;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public String getCode() {
        return code;
    }
}

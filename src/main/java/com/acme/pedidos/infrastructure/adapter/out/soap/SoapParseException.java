package com.acme.pedidos.infrastructure.adapter.out.soap;

public class SoapParseException extends RuntimeException {

    public SoapParseException(String message, Throwable cause) {
        super(message, cause);
    }
}

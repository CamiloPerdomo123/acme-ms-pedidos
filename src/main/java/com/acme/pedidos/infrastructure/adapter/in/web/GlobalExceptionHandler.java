package com.acme.pedidos.infrastructure.adapter.in.web;

import com.acme.pedidos.infrastructure.adapter.out.soap.SoapGatewayException;
import com.acme.pedidos.infrastructure.adapter.out.soap.SoapParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(SoapGatewayException.class)
    public ResponseEntity<Map<String, String>> handleSoapGatewayException(SoapGatewayException ex) {
        log.error("SOAP gateway error [{}]: {}", ex.getCode(), ex.getMessage());
        return ResponseEntity.status(ex.getHttpStatus())
                .body(Map.of("code", ex.getCode(), "error", ex.getMessage()));
    }

    @ExceptionHandler(SoapParseException.class)
    public ResponseEntity<Map<String, String>> handleSoapParseException(SoapParseException ex) {
        log.error("SOAP parse error", ex);
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(Map.of("error", "Error procesando respuesta del servicio externo"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {
        log.error("Unhandled exception [{}]: {}", ex.getClass().getSimpleName(), ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Error interno del servidor"));
    }
}

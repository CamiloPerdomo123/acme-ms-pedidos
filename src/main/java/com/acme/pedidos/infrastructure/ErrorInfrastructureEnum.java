package com.acme.pedidos.infrastructure;

import lombok.Getter;

@Getter
public enum ErrorInfrastructureEnum {

    SOAP_CONNECTION_ERROR("01", "Error, fallo la conexión con el servicio SOAP de envío de pedidos"),
    SOAP_NULL_RESPONSE("02", "Error, la respuesta del servicio SOAP viene vacía"),
    SOAP_PARSE_ERROR("03", "Error, no se pudo procesar la respuesta XML del servicio SOAP"),
    SERVICE_ERROR("04", "Error, servicio no disponible, intente nuevamente en unos momentos");

    private final String code;
    private final String message;

    ErrorInfrastructureEnum(String code, String message) {
        this.code = "MS-" + code;
        this.message = message;
    }
}

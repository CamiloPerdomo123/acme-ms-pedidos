package com.acme.pedidos.infrastructure.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class Setting {

    @Value("${acme.soap.endpoint}")
    private String soapEndpoint;
}

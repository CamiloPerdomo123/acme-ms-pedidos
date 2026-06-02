package com.acme.pedidos.infrastructure.ms;

import com.acme.pedidos.infrastructure.adapter.out.soap.SoapGatewayException;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;

import javax.net.ssl.SSLException;

@Component
public class ConfigWebClient {

    public WebClient buildClient(String baseUrl) {
        try {
            SslContext sslContext = SslContextBuilder.forClient()
                    .trustManager(InsecureTrustManagerFactory.INSTANCE)
                    .build();
            HttpClient httpClient = HttpClient.create()
                    .secure(spec -> spec.sslContext(sslContext));
            return WebClient.builder()
                    .baseUrl(baseUrl)
                    .clientConnector(new ReactorClientHttpConnector(httpClient))
                    .build();
        } catch (SSLException e) {
            throw new RuntimeException("Error configurando SSL para WebClient", e);
        }
    }

    public boolean isRetryableError(Throwable ex) {
        if (ex instanceof SoapGatewayException e) {
            return e.getHttpStatus().is5xxServerError();
        }
        return true;
    }
}

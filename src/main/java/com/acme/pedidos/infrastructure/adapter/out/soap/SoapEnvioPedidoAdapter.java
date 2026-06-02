package com.acme.pedidos.infrastructure.adapter.out.soap;

import com.acme.pedidos.application.port.out.EnvioPedidoGateway;
import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.domain.model.Pedido;
import com.acme.pedidos.infrastructure.config.Setting;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.util.retry.Retry;

import java.time.Duration;

@RequiredArgsConstructor
@Component
public class SoapEnvioPedidoAdapter implements EnvioPedidoGateway {

    private static final Logger log = LoggerFactory.getLogger(SoapEnvioPedidoAdapter.class);

    private final WebClient webClient;
    private final SoapXmlMapper soapXmlMapper;
    private final Setting setting;

    @Override
    public EnvioPedidoRespuesta enviar(Pedido pedido) {
        String soapRequest = soapXmlMapper.toSoapXml(pedido);
        log.info("request {}", setting.getSoapEndpoint());
        log.debug("SOAP request body: {}", soapRequest);
        String soapResponse = webClient.post()
                .uri(setting.getSoapEndpoint())
                .contentType(MediaType.TEXT_XML)
                .bodyValue(soapRequest)
                .retrieve()
                .bodyToMono(String.class)
                .retryWhen(Retry.backoff(3, Duration.ofSeconds(1))
                        .filter(ex -> !(ex instanceof WebClientResponseException e && e.getStatusCode().is4xxClientError())))
                .block();
        log.debug("SOAP respuesta body: {}", soapResponse);
        return soapXmlMapper.fromSoapXml(soapResponse);
    }
}

package com.acme.pedidos.infrastructure.adapter.out.soap;

import com.acme.pedidos.application.port.out.EnvioPedidoGateway;
import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.domain.model.Pedido;
import com.acme.pedidos.infrastructure.ErrorInfrastructureEnum;
import com.acme.pedidos.infrastructure.config.Setting;
import com.acme.pedidos.infrastructure.ms.ConfigWebClient;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import reactor.util.retry.Retry;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class SoapEnvioPedidoAdapter implements EnvioPedidoGateway {

    private static final Logger log = LoggerFactory.getLogger(SoapEnvioPedidoAdapter.class);

    private static final int RETRY_MAX_ATTEMPTS = 3;
    private static final long RETRY_INITIAL_MS = 200L;
    private static final long RETRY_MAX_BACKOFF_S = 2L;
    private static final double RETRY_JITTER = 0.3;

    private final ConfigWebClient configWebClient;
    private final SoapXmlMapper soapXmlMapper;
    private final Setting setting;

    @Override
    public EnvioPedidoRespuesta enviar(Pedido pedido) {
        String soapRequest = soapXmlMapper.toSoapXml(pedido);
        log.info("SOAP request to {}", setting.getSoapEndpoint());
        log.debug("SOAP request body: {}", soapRequest);

        String soapResponse = configWebClient.buildClient(setting.getSoapEndpoint())
                .post()
                .contentType(MediaType.TEXT_XML)
                .bodyValue(soapRequest)
                .retrieve()
                .bodyToMono(String.class)
                .retryWhen(buildRetrySpec())
                .doOnSuccess(r -> log.debug("SOAP response body: {}", r))
                .doOnError(ex -> log.error("SOAP ERROR | endpoint={} | cause={}", setting.getSoapEndpoint(), ex.getMessage()))
                .block();

        return soapXmlMapper.fromSoapXml(soapResponse);
    }

    private Retry buildRetrySpec() {
        return Retry.backoff(RETRY_MAX_ATTEMPTS, Duration.ofMillis(RETRY_INITIAL_MS))
                .maxBackoff(Duration.ofSeconds(RETRY_MAX_BACKOFF_S))
                .jitter(RETRY_JITTER)
                .filter(configWebClient::isRetryableError)
                .doBeforeRetry(signal -> log.info(
                        "Retry SOAP | attempt={} | cause={}",
                        signal.totalRetries() + 1,
                        signal.failure().getMessage()))
                .onRetryExhaustedThrow((spec, signal) -> new SoapGatewayException(
                        ErrorInfrastructureEnum.SERVICE_ERROR.getMessage(),
                        ErrorInfrastructureEnum.SERVICE_ERROR.getCode(),
                        HttpStatus.SERVICE_UNAVAILABLE,
                        signal.failure()
                ));
    }
}

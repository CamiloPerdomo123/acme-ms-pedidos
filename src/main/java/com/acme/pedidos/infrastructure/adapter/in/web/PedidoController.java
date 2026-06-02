package com.acme.pedidos.infrastructure.adapter.in.web;

import com.acme.pedidos.application.port.in.EnviarPedidoUseCase;
import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.infrastructure.adapter.in.web.dto.EnviarPedidoRequest;
import com.acme.pedidos.infrastructure.adapter.in.web.dto.EnviarPedidoResponse;
import com.acme.pedidos.infrastructure.adapter.in.web.dto.EnvioPedidoRespuestaDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final EnviarPedidoUseCase useCase;

    @PostMapping("/enviar")
    public ResponseEntity<EnviarPedidoResponse> enviarPedido(@RequestBody EnviarPedidoRequest request) {

        EnvioPedidoRespuesta respuesta = useCase.enviar(request);
        return ResponseEntity.ok(new EnviarPedidoResponse(
                new EnvioPedidoRespuestaDto(respuesta.codigoEnvio(), respuesta.estado())
        ));
    }
}

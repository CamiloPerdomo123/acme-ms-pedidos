package com.acme.pedidos.application.service;

import com.acme.pedidos.application.port.in.EnviarPedidoUseCase;
import com.acme.pedidos.application.port.out.EnvioPedidoGateway;
import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.domain.model.Pedido;
import com.acme.pedidos.infrastructure.adapter.in.web.dto.EnviarPedidoRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class EnviarPedidoService implements EnviarPedidoUseCase {

    private final EnvioPedidoGateway gateway;

    @Override
    public EnvioPedidoRespuesta enviar(EnviarPedidoRequest request) {
        Pedido pedido = new Pedido(
                request.enviarPedido().numPedido(),
                request.enviarPedido().cantidadPedido(),
                request.enviarPedido().codigoEAN(),
                request.enviarPedido().nombreProducto(),
                request.enviarPedido().numDocumento(),
                request.enviarPedido().direccion()
        );
        return gateway.enviar(pedido);
    }
}

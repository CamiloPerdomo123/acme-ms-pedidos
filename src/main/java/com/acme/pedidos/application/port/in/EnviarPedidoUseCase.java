package com.acme.pedidos.application.port.in;

import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.domain.model.Pedido;
import com.acme.pedidos.infrastructure.adapter.in.web.dto.EnviarPedidoRequest;

public interface EnviarPedidoUseCase {
    EnvioPedidoRespuesta enviar(EnviarPedidoRequest request);
}

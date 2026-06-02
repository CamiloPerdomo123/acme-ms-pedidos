package com.acme.pedidos.application.port.out;

import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.domain.model.Pedido;

public interface EnvioPedidoGateway {
    EnvioPedidoRespuesta enviar(Pedido pedido);
}

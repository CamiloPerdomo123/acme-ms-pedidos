package com.acme.pedidos.infrastructure.adapter.in.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record EnviarPedidoRequest(
        @JsonProperty("enviarPedido")
        PedidoDto enviarPedido
) {}

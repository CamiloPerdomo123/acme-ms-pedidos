package com.acme.pedidos.infrastructure.adapter.in.web.dto;

public record PedidoDto(
        String numPedido,
        String cantidadPedido,
        String codigoEAN,
        String nombreProducto,
        String numDocumento,
        String direccion
) {}

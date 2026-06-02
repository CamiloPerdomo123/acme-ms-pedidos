package com.acme.pedidos.domain.model;

public record Pedido(
        String numPedido,
        String cantidadPedido,
        String codigoEAN,
        String nombreProducto,
        String numDocumento,
        String direccion
) {}

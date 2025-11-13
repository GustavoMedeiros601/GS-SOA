package com.saferoute.pedidos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PedidoRequest {
    private String destinatario;
    private String enderecoEntrega;
    private String descricao;
}

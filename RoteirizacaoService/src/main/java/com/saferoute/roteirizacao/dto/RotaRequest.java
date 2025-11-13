package com.saferoute.roteirizacao.dto;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class RotaRequest {
    private Long pedidoId;
    private String origem;
    private String destino;
}

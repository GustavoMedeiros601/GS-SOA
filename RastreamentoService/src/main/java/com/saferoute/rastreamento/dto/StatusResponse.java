package com.saferoute.rastreamento.dto;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class StatusResponse {
    private Long pedidoId;
    private String status;
    private String rotaId;
    private String localizacao;
}

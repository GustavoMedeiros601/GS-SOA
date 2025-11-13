package com.saferoute.pedidos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RotaResponse {
    private String rotaId;
    private String origem;
    private String destino;
    private double distanciaKm;
    private int tempoEstimadoMin;
}

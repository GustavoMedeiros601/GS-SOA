package com.saferoute.roteirizacao.service;

import com.saferoute.roteirizacao.dto.RotaRequest;
import com.saferoute.roteirizacao.dto.RotaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Service
public class RoteirizacaoServiceImpl {
    private final RestTemplate restTemplate;

    @Value("${saferoute.rastreamento.base-url:http://localhost:8083}")
    private String rastreamentoBaseUrl;

    public RoteirizacaoServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public RotaResponse gerarRota(RotaRequest req) {
        // Simula cálculo com números fixos/aleatórios
        RotaResponse resp = new RotaResponse();
        resp.setRotaId(UUID.randomUUID().toString());
        resp.setOrigem(req.getOrigem());
        resp.setDestino(req.getDestino());
        resp.setDistanciaKm(12.8);
        resp.setTempoEstimadoMin(27);

        // Informa o serviço de rastreamento para iniciar monitoramento
        String url = rastreamentoBaseUrl + "/rastreamento/" + req.getPedidoId() + "/iniciar";
        restTemplate.postForObject(url, java.util.Map.of("rotaId", resp.getRotaId()), Void.class);

        return resp;
    }
}

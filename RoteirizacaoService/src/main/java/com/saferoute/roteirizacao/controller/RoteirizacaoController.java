package com.saferoute.roteirizacao.controller;

import com.saferoute.roteirizacao.common.ApiResponse;
import com.saferoute.roteirizacao.dto.RotaRequest;
import com.saferoute.roteirizacao.dto.RotaResponse;
import com.saferoute.roteirizacao.service.RoteirizacaoServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rotas")
public class RoteirizacaoController {

    private final RoteirizacaoServiceImpl service;

    public RoteirizacaoController(RoteirizacaoServiceImpl service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RotaResponse>> gerar(@RequestBody RotaRequest req) {
        RotaResponse rota = service.gerarRota(req);
        return ResponseEntity.ok(ApiResponse.ok("Rota gerada", rota));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RotaResponse>> obter(@PathVariable String id) {

        // Simulação mock
        RotaResponse rota = new RotaResponse();
        rota.setRotaId(id);
        rota.setOrigem("Centro de Distribuição");
        rota.setDestino("Destino informado");
        rota.setDistanciaKm(12.8);
        rota.setTempoEstimadoMin(27);

        return ResponseEntity.ok(ApiResponse.ok(rota));
    }
}


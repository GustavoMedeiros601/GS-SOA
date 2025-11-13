package com.saferoute.rastreamento.controller;

import com.saferoute.rastreamento.common.ApiResponse;
import com.saferoute.rastreamento.dto.StatusResponse;
import com.saferoute.rastreamento.service.RastreamentoServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/rastreamento")
public class RastreamentoController {
    private final RastreamentoServiceImpl service;
    public RastreamentoController(RastreamentoServiceImpl service) { this.service = service; }

    @PostMapping("/{id}/iniciar")
    public ResponseEntity<ApiResponse<Void>> iniciar(@PathVariable("id") Long pedidoId,
                                                     @RequestBody Map<String, String> body) {
        String rotaId = body.get("rotaId");
        service.iniciar(pedidoId, rotaId);
        return ResponseEntity.ok(ApiResponse.ok("Rastreamento iniciado", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StatusResponse>> obter(@PathVariable("id") Long pedidoId) {
        StatusResponse resp = service.obter(pedidoId);
        if (resp == null) return ResponseEntity.status(404).body(ApiResponse.error("Pedido não encontrado"));
        return ResponseEntity.ok(ApiResponse.ok(resp));
    }

    @PutMapping("/{id}/atualizar")
    public ResponseEntity<ApiResponse<StatusResponse>> atualizar(@PathVariable("id") Long pedidoId,
                                                                 @RequestBody Map<String, String> body) {
        String novoStatus = body.getOrDefault("status", "EM_TRANSITO");
        String localizacao = body.get("localizacao");
        StatusResponse resp = service.atualizar(pedidoId, novoStatus, localizacao);
        if (resp == null) return ResponseEntity.status(404).body(ApiResponse.error("Pedido não encontrado"));
        return ResponseEntity.ok(ApiResponse.ok("Status atualizado", resp));
    }
}

package com.saferoute.pedidos.controller;

import com.saferoute.pedidos.common.ApiResponse;
import com.saferoute.pedidos.dto.PedidoRequest;
import com.saferoute.pedidos.dto.RotaResponse;
import com.saferoute.pedidos.model.Pedido;
import com.saferoute.pedidos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    public PedidoController(PedidoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ApiResponse<Pedido>> criar(@RequestBody PedidoRequest req) {
        Pedido p = Pedido.builder()
                .destinatario(req.getDestinatario())
                .enderecoEntrega(req.getEnderecoEntrega())
                .descricao(req.getDescricao())
                .status("NOVO")
                .build();
        return ResponseEntity.ok(ApiResponse.ok("Pedido criado", service.criar(p)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Pedido>>> listar() {
        return ResponseEntity.ok(ApiResponse.ok(service.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Pedido>> obter(@PathVariable Long id) {
        return service.obter(id)
                .map(p -> ResponseEntity.ok(ApiResponse.ok(p)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("Pedido não encontrado")));
    }

    @PostMapping("/{id}/roteirizar")
    public ResponseEntity<ApiResponse<RotaResponse>> roteirizar(@PathVariable Long id) {
        try {
            RotaResponse rota = service.roteirizar(id);
            return ResponseEntity.ok(ApiResponse.ok("Rota gerada", rota));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }
}

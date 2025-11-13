package com.saferoute.pedidos.service;

import com.saferoute.pedidos.dto.RotaResponse;
import com.saferoute.pedidos.model.Pedido;
import com.saferoute.pedidos.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    private final PedidoRepository repo;
    private final RestTemplate restTemplate;

    @Value("${saferoute.roteirizacao.base-url:http://localhost:8082}")
    private String roteirizacaoBaseUrl;

    public PedidoService(PedidoRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public Pedido criar(Pedido p) {
        p.setStatus("NOVO");
        return repo.save(p);
    }

    public List<Pedido> listar() { return repo.findAll(); }

    public Optional<Pedido> obter(Long id) { return repo.findById(id); }

    public RotaResponse roteirizar(Long pedidoId) {
        Pedido pedido = repo.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        String url = roteirizacaoBaseUrl + "/rotas";
        var payload = java.util.Map.of(
                "pedidoId", pedido.getId(),
                "origem", "Centro de Distribuicao",
                "destino", pedido.getEnderecoEntrega()
        );
        RotaResponse rota = restTemplate.postForObject(url, payload, RotaResponse.class);
        pedido.setStatus("ROTEIRIZADO");
        repo.save(pedido);
        return rota;
    }

}


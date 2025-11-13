package com.saferoute.rastreamento.service;

import com.saferoute.rastreamento.dto.StatusResponse;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RastreamentoServiceImpl {
    private final Map<Long, StatusResponse> statusMap = new ConcurrentHashMap<>();

    public void iniciar(Long pedidoId, String rotaId) {
        StatusResponse status = new StatusResponse();
        status.setPedidoId(pedidoId);
        status.setRotaId(rotaId);
        status.setStatus("EM_TRANSITO");
        status.setLocalizacao("Centro de Distribuicao");
        statusMap.put(pedidoId, status);
    }

    public StatusResponse obter(Long pedidoId) {
        return statusMap.getOrDefault(pedidoId, null);
    }

    public StatusResponse atualizar(Long pedidoId, String novoStatus, String localizacao) {
        StatusResponse status = statusMap.get(pedidoId);
        if (status == null) return null;
        status.setStatus(novoStatus);
        if (localizacao != null) status.setLocalizacao(localizacao);
        return status;
    }
}

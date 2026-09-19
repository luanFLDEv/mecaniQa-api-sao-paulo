package br.com.mecaniQA.api.dto;

import br.com.mecaniQA.api.Enums.StatusPedidoPecas;


public class StatusPedidoChangeDTO {
    private StatusPedidoPecas novoStatus;

    // Construtores
    public StatusPedidoChangeDTO() {
    }

    public StatusPedidoChangeDTO(StatusPedidoPecas novoStatus) {
        this.novoStatus = novoStatus;
    }

    // Getters e Setters
    public StatusPedidoPecas getNovoStatus() {
        return novoStatus;
    }

    public void setNovoStatus(StatusPedidoPecas novoStatus) {
        this.novoStatus = novoStatus;
    }

    @Override
    public String toString() {
        return "StatusPedidoChangeDTO{" +
                "novoStatus=" + novoStatus +
                '}';
    }
}
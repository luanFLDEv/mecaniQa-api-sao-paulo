package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.Enums.StatusPedidoPecas;
import br.com.mecaniQA.api.model.PedidoPecas;
import java.util.ArrayList;
import java.util.List;


public class PedidoPecasRepository {
    private static PedidoPecasRepository instance;
    private List<PedidoPecas> pedidosPecas;

    private PedidoPecasRepository() {
        this.pedidosPecas = new ArrayList<>();
    }


    public static PedidoPecasRepository getInstance() {
        if (instance == null) {
            instance = new PedidoPecasRepository();
        }
        return instance;
    }

    public PedidoPecas cadastrar(PedidoPecas pedidoPecas) {
        if (pedidoPecas != null) {
            this.pedidosPecas.add(pedidoPecas);
        }
        return pedidoPecas;
    }

    public List<PedidoPecas> listarTodos() {
        return new ArrayList<>(pedidosPecas);
    }


    public PedidoPecas buscarPorNumero(Long numero) {
        for (PedidoPecas pedido : pedidosPecas) {
            if (pedido.getNumeroPedido() == numero) {
                return pedido;
            }
        }
        return null;
    }

    /**
     * Lista todos os pedidos de uma ordem de serviço
     */
    public List<PedidoPecas> buscarPorOrdemServicoId(Long ordemServicoId) {
        List<PedidoPecas> pedidosOs = new ArrayList<>();
        for (PedidoPecas pedido : pedidosPecas) {
            if (pedido.getOrdemServico() != null &&
                    pedido.getOrdemServico().getNumeroOS() == ordemServicoId) {
                pedidosOs.add(pedido);
            }
        }
        return pedidosOs;
    }


    public List<PedidoPecas> buscarPorStatus(StatusPedidoPecas status) {
        List<PedidoPecas> pedidosStatus = new ArrayList<>();
        for (PedidoPecas pedido : pedidosPecas) {
            if (pedido.getStatus() == status) {
                pedidosStatus.add(pedido);
            }
        }
        return pedidosStatus;
    }


    public PedidoPecas atualizar(Long numero, PedidoPecas pedidoAtualizado) {
        PedidoPecas pedidoExistente = buscarPorNumero(numero);
        if (pedidoExistente != null) {
            pedidoExistente.setOrdemServico(pedidoAtualizado.getOrdemServico());
            pedidoExistente.setStatus(pedidoAtualizado.getStatus());
            pedidoExistente.setFornecedor(pedidoAtualizado.getFornecedor());
            pedidoExistente.setObservacoes(pedidoAtualizado.getObservacoes());
        }
        return pedidoExistente;
    }

    public PedidoPecas atualizarStatus(Long numero, StatusPedidoPecas novoStatus) {
        PedidoPecas pedidoExistente = buscarPorNumero(numero);
        if (pedidoExistente != null) {
            pedidoExistente.setStatus(novoStatus);
            if (novoStatus == StatusPedidoPecas.ENTREGUE) {
                pedidoExistente.marcarEntregue();
            }
        }
        return pedidoExistente;
    }


    public PedidoPecas registrarPagamento(Long numero, double valor) {
        PedidoPecas pedidoExistente = buscarPorNumero(numero);
        if (pedidoExistente != null) {
            pedidoExistente.registrarPagamento(valor);
        }
        return pedidoExistente;
    }


    public PedidoPecas deletar(Long numero) {
        PedidoPecas pedido = buscarPorNumero(numero);
        if (pedido != null) {
            pedidosPecas.remove(pedido);
        }
        return pedido;
    }


    public int getTotalPedidos() {
        return pedidosPecas.size();
    }


    public void limpar() {
        pedidosPecas.clear();
    }
}
package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.Enums.StatusPedidoPecas;
import br.com.mecaniQA.api.model.PedidoPecas;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository para persistência de Pedidos de Peças em memória.
 * Implementa o padrão Singleton para garantir uma única instância.
 */
public class PedidoPecasRepository {
    private static PedidoPecasRepository instance;
    private List<PedidoPecas> pedidosPecas;

    private PedidoPecasRepository() {
        this.pedidosPecas = new ArrayList<>();
    }

    /**
     * Obtém a instância única do repository
     */
    public static PedidoPecasRepository getInstance() {
        if (instance == null) {
            instance = new PedidoPecasRepository();
        }
        return instance;
    }

    /**
     * Cadastra um novo pedido de peças
     */
    public PedidoPecas cadastrar(PedidoPecas pedidoPecas) {
        if (pedidoPecas != null) {
            this.pedidosPecas.add(pedidoPecas);
        }
        return pedidoPecas;
    }

    /**
     * Lista todos os pedidos de peças
     */
    public List<PedidoPecas> listarTodos() {
        return new ArrayList<>(pedidosPecas);
    }

    /**
     * Busca um pedido de peças pelo número
     */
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

    /**
     * Lista todos os pedidos com um status específico
     */
    public List<PedidoPecas> buscarPorStatus(StatusPedidoPecas status) {
        List<PedidoPecas> pedidosStatus = new ArrayList<>();
        for (PedidoPecas pedido : pedidosPecas) {
            if (pedido.getStatus() == status) {
                pedidosStatus.add(pedido);
            }
        }
        return pedidosStatus;
    }

    /**
     * Atualiza um pedido de peças
     */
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

    /**
     * Atualiza apenas o status de um pedido de peças
     */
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

    /**
     * Registra um pagamento para um pedido
     */
    public PedidoPecas registrarPagamento(Long numero, double valor) {
        PedidoPecas pedidoExistente = buscarPorNumero(numero);
        if (pedidoExistente != null) {
            pedidoExistente.registrarPagamento(valor);
        }
        return pedidoExistente;
    }

    /**
     * Deleta um pedido de peças
     */
    public PedidoPecas deletar(Long numero) {
        PedidoPecas pedido = buscarPorNumero(numero);
        if (pedido != null) {
            pedidosPecas.remove(pedido);
        }
        return pedido;
    }

    /**
     * Retorna a quantidade de pedidos de peças
     */
    public int getTotalPedidos() {
        return pedidosPecas.size();
    }

    /**
     * Limpa todos os pedidos de peças (útil para testes)
     */
    public void limpar() {
        pedidosPecas.clear();
    }
}
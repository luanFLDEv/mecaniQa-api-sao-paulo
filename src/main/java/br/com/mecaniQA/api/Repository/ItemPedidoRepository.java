package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.ItemPedido;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository para persistência de Itens de Pedido em memória.
 * Implementa o padrão Singleton para garantir uma única instância.
 */
public class ItemPedidoRepository {
    private static ItemPedidoRepository instance;
    private List<ItemPedido> itens;

    private ItemPedidoRepository() {
        this.itens = new ArrayList<>();
    }

    /**
     * Obtém a instância única do repository
     */
    public static ItemPedidoRepository getInstance() {
        if (instance == null) {
            instance = new ItemPedidoRepository();
        }
        return instance;
    }

    /**
     * Cadastra um novo item de pedido
     */
    public ItemPedido cadastrar(ItemPedido item) {
        if (item != null) {
            itens.add(item);
        }
        return item;
    }

    /**
     * Lista todos os itens
     */
    public List<ItemPedido> listarTodos() {
        return new ArrayList<>(itens);
    }

    /**
     * Busca um item pelo ID
     */
    public ItemPedido buscarPorId(Long id) {
        for (ItemPedido item : itens) {
            if (item.getIdItem() == id) {
                return item;
            }
        }
        return null;
    }

    /**
     * Lista todos os itens de um pedido específico
     */
    public List<ItemPedido> buscarPorPedidoId(Long pedidoId) {
        List<ItemPedido> itensPedido = new ArrayList<>();
        for (ItemPedido item : itens) {
            if (item.getPedidoPecas() != null &&
                    item.getPedidoPecas().getNumeroPedido() == pedidoId) {
                itensPedido.add(item);
            }
        }
        return itensPedido;
    }

    /**
     * Lista todos os itens de uma peça específica
     */
    public List<ItemPedido> buscarPorPecaId(Long pecaId) {
        List<ItemPedido> itensPeca = new ArrayList<>();
        for (ItemPedido item : itens) {
            if (item.getPeca() != null &&
                    item.getPeca().getCodigoUnico() == pecaId) {
                itensPeca.add(item);
            }
        }
        return itensPeca;
    }

    /**
     * Atualiza um item de pedido
     */
    public ItemPedido atualizar(Long id, ItemPedido itemAtualizado) {
        ItemPedido itemExistente = buscarPorId(id);
        if (itemExistente != null) {
            itemExistente.setPeca(itemAtualizado.getPeca());
            itemExistente.setQuantidade(itemAtualizado.getQuantidade());
            itemExistente.setPrecoUnitario(itemAtualizado.getPrecoUnitario());
            itemExistente.setObservacoes(itemAtualizado.getObservacoes());
        }
        return itemExistente;
    }

    /**
     * Atualiza apenas a quantidade e preço de um item
     */
    public ItemPedido atualizarQuantidadeEPreco(Long id, int novaQuantidade, double novoPreco) {
        ItemPedido itemExistente = buscarPorId(id);
        if (itemExistente != null) {
            itemExistente.atualizar(novaQuantidade, novoPreco);
        }
        return itemExistente;
    }

    /**
     * Deleta um item de pedido
     */
    public ItemPedido deletar(Long id) {
        ItemPedido item = buscarPorId(id);
        if (item != null) {
            // Remove do pedido associado
            if (item.getPedidoPecas() != null) {
                item.getPedidoPecas().removerItem(item);
            }
            itens.remove(item);
        }
        return item;
    }

    /**
     * Retorna a quantidade de itens
     */
    public int getTotalItens() {
        return itens.size();
    }

    /**
     * Limpa todos os itens (útil para testes)
     */
    public void limpar() {
        itens.clear();
    }
}
package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.ItemPedido;
import java.util.ArrayList;
import java.util.List;


public class ItemPedidoRepository {
    private static ItemPedidoRepository instance;
    private List<ItemPedido> itens;

    private ItemPedidoRepository() {
        this.itens = new ArrayList<>();
    }


    public static ItemPedidoRepository getInstance() {
        if (instance == null) {
            instance = new ItemPedidoRepository();
        }
        return instance;
    }


    public ItemPedido cadastrar(ItemPedido item) {
        if (item != null) {
            itens.add(item);
        }
        return item;
    }

    public List<ItemPedido> listarTodos() {
        return new ArrayList<>(itens);
    }


    public ItemPedido buscarPorId(Long id) {
        for (ItemPedido item : itens) {
            if (item.getIdItem() == id) {
                return item;
            }
        }
        return null;
    }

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

    public ItemPedido atualizarQuantidadeEPreco(Long id, int novaQuantidade, double novoPreco) {
        ItemPedido itemExistente = buscarPorId(id);
        if (itemExistente != null) {
            itemExistente.atualizar(novaQuantidade, novoPreco);
        }
        return itemExistente;
    }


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


    public int getTotalItens() {
        return itens.size();
    }


    public void limpar() {
        itens.clear();
    }
}
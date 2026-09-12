package br.com.mecaniQA.api.model;

import java.time.LocalDateTime;

/**
 * Entidade Associativa que relaciona uma Peça a um Pedido de Peças.
 * Permite que múltiplas peças diferentes sejam adicionadas a um mesmo pedido,
 * cada uma com sua quantidade e preço específico.
 *
 * Esta é uma típica entidade de relacionamento many-to-many entre:
 * - PedidoPecas (1 pedido pode ter muitos itens)
 * - Pecas (1 peça pode estar em muitos pedidos)
 */
public class ItemPedido {
    private long idItem;
    private PedidoPecas pedidoPecas;
    private Pecas peca;
    private int quantidade;
    private double precoUnitario;
    private double subtotal;
    private String observacoes;
    private LocalDateTime dataCriacao;
    private static long contador = 1;

    /**
     * Construtor completo do ItemPedido
     */
    public ItemPedido(PedidoPecas pedidoPecas, Pecas peca, int quantidade, double precoUnitario) {
        if (pedidoPecas == null) {
            throw new IllegalArgumentException("Pedido de peças não pode ser nulo");
        }
        if (peca == null) {
            throw new IllegalArgumentException("Peça não pode ser nula");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        if (precoUnitario < 0) {
            throw new IllegalArgumentException("Preço unitário não pode ser negativo");
        }

        this.idItem = contador++;
        this.pedidoPecas = pedidoPecas;
        this.peca = peca;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.subtotal = calcularSubtotal();
        this.dataCriacao = LocalDateTime.now();
    }

    /**
     * Construtor vazio (para uso em frameworks)
     */
    public ItemPedido() {
        this.idItem = contador++;
        this.dataCriacao = LocalDateTime.now();
    }

    // ==================== MÉTODOS DE NEGÓCIO ====================

    /**
     * Calcula o subtotal do item (quantidade × preço unitário)
     */
    private double calcularSubtotal() {
        return this.quantidade * this.precoUnitario;
    }

    /**
     * Atualiza a quantidade e recalcula o subtotal
     */
    public void atualizarQuantidade(int novaQuantidade) {
        if (novaQuantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        this.quantidade = novaQuantidade;
        this.subtotal = calcularSubtotal();
    }

    /**
     * Atualiza o preço unitário e recalcula o subtotal
     */
    public void atualizarPrecoUnitario(double novoPreco) {
        if (novoPreco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.precoUnitario = novoPreco;
        this.subtotal = calcularSubtotal();
    }

    /**
     * Atualiza tanto quantidade quanto preço
     */
    public void atualizar(int novaQuantidade, double novoPreco) {
        atualizarQuantidade(novaQuantidade);
        atualizarPrecoUnitario(novoPreco);
    }

    // ==================== GETTERS E SETTERS ====================

    public long getIdItem() {
        return idItem;
    }

    public PedidoPecas getPedidoPecas() {
        return pedidoPecas;
    }

    public void setPedidoPecas(PedidoPecas pedidoPecas) {
        this.pedidoPecas = pedidoPecas;
    }

    public Pecas getPeca() {
        return peca;
    }

    public void setPeca(Pecas peca) {
        this.peca = peca;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        this.quantidade = quantidade;
        this.subtotal = calcularSubtotal();
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        if (precoUnitario < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.precoUnitario = precoUnitario;
        this.subtotal = calcularSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    @Override
    public String toString() {
        return "ItemPedido{" +
                "idItem=" + idItem +
                ", peca=" + (peca != null ? peca.getNome() : "null") +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                ", subtotal=" + subtotal +
                '}';
    }
}
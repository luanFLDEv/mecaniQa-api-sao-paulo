package br.com.mecaniQA.api.model;

import br.com.mecaniQA.api.Enums.CategoriaPeca;
import java.time.LocalDateTime;

public class Pecas(){
    private long codigoUnico;
    private String nome;
    private String fornecedorMarca;
    private Integer quantidadeEstoque;
    private double precoCusto;
    private double precoVenda;
    private double tamanho;
    private String cor;
    private LocalDateTime dataCadastro;
    private LocalDateTime dataAtualizacao;
    private CategoriaPeca categoriaPeca;

    public Pecas(long codigoUnico,String nome,String fornecedorMarca,Integer quantidadeEstoque, double precoCusto,double precoVenda,LocalDateTime dataCadastro, LocalDateTime dataAtualizacao,Categoriapecas categoriaPeca ) {
        this.codigoUnico=codigoUnico;
        this.nome=nome;
        this.fornecedorMarca=fornecedorMarca;
        this.quantidadeEstoque=quantidadeEstoque;
        this.precoCusto=precoCusto;
        this.precoVenda=precoVenda;
        this.dataCadastro=dataCadastro;
        this.dataAtualizacao=dataAtualizacao;
        this.categoriaPeca=categoriaPeca;
        this.cor=null;
        this.tamanho=0.0;
    }

}
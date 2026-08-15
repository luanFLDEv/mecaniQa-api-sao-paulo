package br.com.mecaniQA.api.model;

import java.time.LocalDateTime;

public class Servicos {
    private long codUnico;
    private String nomeServico;
    private double tempoEstiamdoMinutos;
    private double custoTabelado;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtuallizacao;

    public Servicos(long codUnico,String nomeServico,double tempoEstiamdoMinutos,double custoTabelado,LocalDateTime dataCriacao, LocalDateTime dataAtuallizacao){
        this.codUnico=codUnico;
        this.nomeServico=nomeServico;
        this.tempoEstiamdoMinutos=tempoEstiamdoMinutos;
        this.custoTabelado=custoTabelado;
        this.dataCriacao=dataCriacao;
        this.dataAtuallizacao=dataAtuallizacao;
    }

}
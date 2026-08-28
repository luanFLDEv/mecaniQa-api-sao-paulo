package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Servicos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServicosRepository {
    private static ServicosRepository instance;
    private List<Servicos> servicos;

    private ServicosRepository(){
        this.servicos=new ArrayList<>();
    }
    public static ServicosRepository getInstance(){
        if(instance==null){
            instance=new ServicosRepository();
        }
        return instance;
    }
    public Servicos buscarServicoPorCodgio(Long id){
        for(Servicos s:servicos){
            if(s.getCodUnico()==id){
                return s;
            }
        }
        return null;
    }
    public Servicos cadastrarServico(Servicos servico){
        servicos.add(servico);
        return servico;
    }
    public List<Servicos>listarTodosServicos(){
        return servicos;
    }
    public Servicos atualizarServico(Long id,Servicos servicoAtualizacao){
        Servicos servico= buscarServicoPorCodgio(id);
        if(servico==null){
            return null;
        }
        servico.setDataAtualizacao(LocalDateTime.now());
        servico.setCustoTabelado(servicoAtualizacao.getCustoTabelado());
        servico.setTempoEstimadoMinutos(servicoAtualizacao.getTempoEstimadoMinutos());
        return servico;
    }
    public Servicos deletarServico(Long id){
        Servicos servicoDeletar=buscarServicoPorCodgio(id);
        if(servicoDeletar==null){
            return null;
        }
        servicos.remove(servicoDeletar);
        return servicoDeletar;
    }
}

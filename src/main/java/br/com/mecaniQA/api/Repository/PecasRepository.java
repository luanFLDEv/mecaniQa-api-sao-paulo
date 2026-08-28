package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Pecas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PecasRepository {
    private static PecasRepository instance ;
    private List<Pecas> pecas;
    private PecasRepository(){
        this.pecas=new ArrayList<>();
    }
    public static PecasRepository getInstance(){
        if(instance==null){
            instance =new PecasRepository();
        }
        return instance ;
    }
    public Pecas cadastrar(Pecas peca){
        pecas.add(peca);
        return peca;
    }
    public List<Pecas> listarTodas(){
        return pecas;
    }
    public Pecas atualizarPeca(Long id,Pecas pecaAtualizar){
    Pecas pecaAlterar=buscarPorCodigo(id);
    if(pecaAlterar==null){
        return null;
    }
    pecaAlterar.setDataAtualizacao(LocalDateTime.now());
    pecaAlterar.setPrecoCusto(pecaAtualizar.getPrecoCusto());
    pecaAlterar.setPrecoVenda(pecaAtualizar.getPrecoVenda());
    pecaAlterar.setQuantidadeEstoque(pecaAtualizar.getQuantidadeEstoque());
    return pecaAlterar;
    }
    public Pecas buscarPorCodigo(Long id){
        for(Pecas p:pecas){
            if(p.getCodigoUnico()==id){
                return p;
            }
        }
        return null;
    }
    public Pecas deletarPeca(Long id){
        Pecas pecaDeletar= buscarPorCodigo(id);
        if(pecaDeletar==null){
            return null;
        }
        pecas.remove(pecaDeletar);
        return pecaDeletar;
    }
}

package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Pecas;

import java.util.ArrayList;
import java.util.List;

public class PecasRepository {
    private static PecasRepository insance;
    private List<Pecas> pecas;
    private PecasRepository(){
        this.pecas=new ArrayList<>();
    }
    private static PecasRepository getInstance(){
        if(insance==null){
            insance=new PecasRepository();
        }
        return insance;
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
    public  boolean deletarPeca(Long id){
       Pecas pecaDeletar= buscarPorCodigo(id);
       for (Pecas p:pecas){
           if(p.getCodigoUnico()==id){
               pecas.remove(p);
                return true;
               }
       }
       return false;
    }
}


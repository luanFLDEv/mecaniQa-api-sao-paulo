package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Servicos;

import java.util.ArrayList;
import java.util.List;

public class ServicosRepository {
    private static ServicosRepository instance;
    private  List<Servicos> servicos;
    private ServicosRepository(){
        this.servicos=new ArrayList<>();
    }
    private static ServicosRepository getInstance(){
        if(instance==null){
            instance=new ServicosRepository();
        }
        return instance;
    }
}

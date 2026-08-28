package br.com.mecaniQA.api.controller;

import br.com.mecaniQA.api.Repository.ServicosRepository;
import br.com.mecaniQA.api.model.Servicos;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicos")
public class servicosContoller {
    ServicosRepository servicosRepository=ServicosRepository.getInstance();

    @GetMapping
    public List<Servicos> listarServicos(){
        return servicosRepository.listarTodosServicos();
    }

    @PostMapping("/cadastar")
    public ResponseEntity<Servicos> cadastrarServico(@RequestBody Servicos servicos){
        return ResponseEntity.status(HttpStatus.CREATED).body(servicosRepository.cadastrarServico(servicos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Servicos> atulizarServico(@PathVariable Long id,@RequestBody Servicos servicos){
        Servicos servicos1= servicosRepository.atualizarServico(id, servicos);
        if(servicos1==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Servicos> deletarServico(@PathVariable Long id){
        Servicos servicos =servicosRepository.deletarServico(id);
        if(servicos==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

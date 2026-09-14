package br.edu.fag.catalogservice.controller;

import java.util.Map;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.edu.fag.catalogservice.service.InterfaseContr;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

private final InterfaseContr service;
public ProdutoController(InterfaseContr servico){
  this.service = servico;
}



    @PostMapping
    public ResponseEntity<Map<String, Object>> criar(@RequestBody Map<String, Object> dados) {

        
        return service.criar(dados);

    }
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> buscarAtivos(){
        return service.buscarAtivos();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Map<String, Object>> desativar(@PathVariable Long id){
        return service.desativar(id);
    }
    
    

}

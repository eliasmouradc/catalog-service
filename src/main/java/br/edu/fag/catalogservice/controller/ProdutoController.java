package br.edu.fag.catalogservice.controller;

import java.util.Map;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.edu.fag.catalogservice.service.InterfaseContr;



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


}

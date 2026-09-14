package br.edu.fag.catalogservice.service;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;

import br.edu.fag.catalogservice.modelo.Produto;

public interface InterfaseContr {

    ResponseEntity<Map<String, Object>> criar(Map<String, Object> dados); 
    
    ResponseEntity<Map<String, Object>> buscarPorId(Long id);
    ResponseEntity<List<Map<String, Object>>> buscarAtivos();
    ResponseEntity<Map<String, Object>> desativar(Long id);

    
}

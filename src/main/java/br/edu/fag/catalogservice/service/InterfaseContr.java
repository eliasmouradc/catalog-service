package br.edu.fag.catalogservice.service;
import java.util.Map;
import org.springframework.http.ResponseEntity;

public interface InterfaseContr {

    ResponseEntity<Map<String, Object>> criar(Map<String, Object> dados); 
        
    
}

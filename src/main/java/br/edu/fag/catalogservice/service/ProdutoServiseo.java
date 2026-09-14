package br.edu.fag.catalogservice.service;
import java.util.LinkedHashMap;
import  java.util.Map;

import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import br.edu.fag.catalogservice.repository.ProdutoRepositorio;

import java.util.List;
import java.util.ArrayList;
import br.edu.fag.catalogservice.modelo.Produto;

@Service
public class ProdutoServiseo implements InterfaseContr{
    
    private final ProdutoRepositorio ProdutoRepositorio;
    
    private static final double PRECO_DE_PRODUTO_DE_ALTO_VALOR = 1000.00;
    
    public ProdutoServiseo(ProdutoRepositorio produtoRepositorio){
        this.ProdutoRepositorio = produtoRepositorio;
    }

@Override
    public ResponseEntity<Map<String, Object>> criar(Map<String, Object> dados) {
    

        String nome = texto(dados.get("nome"));
        String descricao = texto(dados.get("descricao"));
        Double preco = numeroDecimal(dados.get("preco"));

        // Validações básicas dos dados recebidos
        
        if (nome == null || nome.isBlank()) {
            return ResponseEntity.badRequest().body(erro("O nome do produto é obrigatório."));
        }

        if (preco == null) {
            return ResponseEntity.badRequest().body(erro("O preço do produto deve ser um número válido."));
        }

        if (preco <= 0) {
            return ResponseEntity.badRequest().body(erro("O preço do produto deve ser maior que zero."));
        }

        nome = nome.trim();
        descricao = descricao == null ? null : descricao.trim();

        // regras de negocio
        if (nome.length() < 3) {
            return ResponseEntity.badRequest().body(
                    erro("O nome do produto deve ter pelo menos 3 caracteres."));
        }

        // Regra de negócio 2
        if (preco >= PRECO_DE_PRODUTO_DE_ALTO_VALOR
                && (descricao == null || descricao.isBlank())) {
            return ResponseEntity.badRequest().body(
                    erro("Produtos a partir de R$ 1.000,00 devem possuir uma descrição."));
        }


 preco = Math.round(preco * 100.0) / 100.0;

LocalDateTime criadoEm = LocalDateTime.now();
Number chave = ProdutoRepositorio.salvar(nome,
                                        descricao,
                                        preco,
                                        criadoEm,true);

Map<String, Object> resposta = new LinkedHashMap<>();
    resposta.put("id",chave.intValue());
    resposta.put("nome",nome);
    resposta.put("descricao", descricao);
    resposta.put("preco", preco);
    resposta.put("criadoEm", criadoEm);

    

return ResponseEntity.status(HttpStatus.CREATED).body(resposta);

}

@Override
public ResponseEntity<Map<String, Object>> buscarPorId(Long id){
    try{
        Produto produto = ProdutoRepositorio.buscarPorId(id);

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("id", produto.getId());
        resposta.put("nome", produto.getNome());
        resposta.put("descricao", produto.getDescricao());
        resposta.put("preco", produto.getPreco());
        resposta.put("active", produto.getActive());
        resposta.put("CriadoEm", produto.getCriadoEm());

        return ResponseEntity.ok(resposta);
    }catch(Exception excecao){
        return ResponseEntity.notFound().build();
    }
}
@Override 
    public ResponseEntity<List<Map<String, Object>>> buscarAtivos(){

        List<Produto> produtos = ProdutoRepositorio.buscarAtivos();
        List<Map<String, Object>> resposta = new ArrayList<>();

        for(Produto produto: produtos){
            Map<String, Object> item = new LinkedHashMap<>();

            item.put("id", produto.getId());
            item.put("nome", produto.getNome());
            item.put("descricao",produto.getDescricao());
            item.put("preco", produto.getPreco());
            item.put("active", produto.getActive());
            item.put("CriadoEm", produto.getCriadoEm());

            resposta.add(item);
        }
        return ResponseEntity.ok(resposta);
    }

@Override 
    public ResponseEntity<Map<String, Object>> desativar(Long id){

        try{
            Produto produto = ProdutoRepositorio.buscarPorId(id);
            ProdutoRepositorio.desativar(id);

            Map<String, Object> resposta = new LinkedHashMap<>();

            resposta.put("id", produto.getId());
            resposta.put("nome", produto.getNome());
            resposta.put("descricao", produto.getDescricao());
            resposta.put("preco", produto.getPreco());
            resposta.put("active", false);
            resposta.put("CriadoEm", produto.getCriadoEm());

            return ResponseEntity.ok(resposta);
        }catch(Exception excecao){
            return ResponseEntity.notFound().build();
        }

    }


    private String texto(Object valor) {
        return valor instanceof String ? (String) valor : null;
    }

    private Double numeroDecimal(Object valor) {
        if (valor == null) {
            return null;
        }

        try {
            String numero = valor.toString().trim().replace(',', '.');
            double resultado = Double.parseDouble(numero);
            return Double.isFinite(resultado) ? resultado : null;
        } catch (NumberFormatException excecao) {
            return null;
        }
    }

    private Map<String, Object> erro(String mensagem) {
        return Map.of("erro", mensagem);
    }

}

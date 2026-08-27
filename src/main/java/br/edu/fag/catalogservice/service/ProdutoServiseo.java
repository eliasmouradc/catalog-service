package br.edu.fag.catalogservice.service;
import java.util.LinkedHashMap;
import  java.util.Map;

import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import br.edu.fag.catalogservice.repository.ProdutoRepositorio;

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
                                        criadoEm);

Map<String, Object> resposta = new LinkedHashMap<>();
    resposta.put("id",chave.intValue());
    resposta.put("nome",nome);
    resposta.put("descricao", descricao);
    resposta.put("preco", preco);
    resposta.put("criadoEm", criadoEm);

return ResponseEntity.status(HttpStatus.CREATED).body(resposta);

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

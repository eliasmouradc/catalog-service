package br.edu.fag.catalogservice.modelo;

import java.time.LocalDateTime;
//import java.time.LocalDateTime;
//import java.util.LinkedHashMap;
//import java.util.Map;

public class Produto {

    private Long id;
    private String nome;
    private String descricao;
    private Double preco;
    private LocalDateTime criadoEm;
    private boolean active;

    public Produto(){

    }

    public Produto(Long id, String nome, String descricao, Double preco, LocalDateTime criadoEm, boolean active){
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.criadoEm = criadoEm;
        this.active = active;
    }

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getDescricao(){
        return descricao;
    }

    public double getPreco(){
        return preco;
    }

    public LocalDateTime getCriadoEm(){
        return criadoEm;
    }

    public  boolean getActive(){
        return active;
    }



















    /*   Map<String, Object> resposta = new LinkedHashMap<>();

        resposta.put("id", chave.longValue());
        resposta.put("nome", nome);
        resposta.put("descricao", descricao);
        resposta.put("preco", preco);
        resposta.put("criadoEm", criadoEm);
*/





        
    
}



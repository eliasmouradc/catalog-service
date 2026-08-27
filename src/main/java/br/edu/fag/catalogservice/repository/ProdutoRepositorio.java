
package br.edu.fag.catalogservice.repository;


import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;


@Repository
public class ProdutoRepositorio {


    private final JdbcTemplate jdbcTemplate;

    public ProdutoRepositorio(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }


    public Number salvar(String nome, String descricao, Double preco, LocalDateTime criadoEm){

        KeyHolder chaveGerada = new GeneratedKeyHolder();
        String nomeParaSalvar = nome;
        String descricaoParaSalvar = descricao;
        Double precoParaSalvar = preco;

        jdbcTemplate.update(conexao -> {
            PreparedStatement comando = conexao.prepareStatement(
                    "INSERT INTO produtos (nome, descricao, preco, criado_em) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            comando.setString(1, nomeParaSalvar);
            comando.setString(2, descricaoParaSalvar);
            comando.setDouble(3, precoParaSalvar);
            comando.setTimestamp(4, Timestamp.valueOf(criadoEm));

            return comando;

        }, chaveGerada);

        Number chave = chaveGerada.getKey();




        return chave;
    }


}
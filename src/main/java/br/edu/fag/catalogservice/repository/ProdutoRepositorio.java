
package br.edu.fag.catalogservice.repository;


import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import br.edu.fag.catalogservice.modelo.Produto;


@Repository
public class ProdutoRepositorio {


    private final JdbcTemplate jdbcTemplate;

    public ProdutoRepositorio(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }


    public Number salvar(String nome, String descricao, Double preco, LocalDateTime criadoEm, boolean active){

        KeyHolder chaveGerada = new GeneratedKeyHolder();
        String nomeParaSalvar = nome;
        String descricaoParaSalvar = descricao;
        Double precoParaSalvar = preco;
        boolean activeProduto = active;

        jdbcTemplate.update(conexao -> {
            PreparedStatement comando = conexao.prepareStatement(
                    "INSERT INTO produtos (nome, descricao, preco, criado_em, active) VALUES (?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            comando.setString(1, nomeParaSalvar);
            comando.setString(2, descricaoParaSalvar);
            comando.setDouble(3, precoParaSalvar);
            comando.setTimestamp(4, Timestamp.valueOf(criadoEm));
            comando.setBoolean(5, activeProduto);
            return comando;

        }, chaveGerada);

        Number chave = chaveGerada.getKey();




        return chave;
    }

    public Produto buscarPorId(Long id){
        String sql = "select id, nome, descricao, preco, criado_em, active "  +
                        "from produtos where id = ? ";

        return jdbcTemplate.queryForObject(sql, (rs, linha)->
        new Produto(
            rs.getLong("id"),
            rs.getString("nome"),
            rs.getString("descricao"),
            rs.getDouble("preco"),
            rs.getTimestamp("criado_em").toLocalDateTime(),
            rs.getBoolean("active")
        ),
        id
    );
    }

    public java.util.List<Produto> buscarAtivos(){
        String sql = "select id, nome, descricao, preco, criado_em, active "  +
                        "from produtos where active = true ";
        
        return jdbcTemplate.query(sql, (rs, linha)->
            new Produto(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getDouble("preco"),
                rs.getTimestamp("criado_em").toLocalDateTime(),
                rs.getBoolean("active")
            )
        );
    }

    public int desativar(Long id){
        String sql = "update produtos set active = false where id = ?";
        return jdbcTemplate.update(sql, id);
    }


}
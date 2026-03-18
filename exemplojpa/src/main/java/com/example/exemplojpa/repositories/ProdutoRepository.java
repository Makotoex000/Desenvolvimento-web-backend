package com.example.exemplojpa.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.exemplojpa.models.Produto;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class ProdutoRepository {
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Produto salvar(Produto produto){
        return entityManager.merge(produto);
    }

    public List<Produto> listar() {
        return entityManager.createQuery(
            "FROM Produto p", Produto.class).getResultList();
    }
    
    public Produto buscarPorId(Long id) {
        return entityManager.find(
            Produto.class, id);
    }
    
    public List<Produto> listarPorCategoria(Long idCategoria) {
    return entityManager.createQuery(
            "FROM Produto p WHERE p.categoria.id = :idCategoria", Produto.class)
            .setParameter("idCategoria", idCategoria)  // ← passa o valor aqui
            .getResultList();
    }

    public List<Produto> listarComEstoqueMenorQue(Integer quantidade){
        return entityManager.createQuery("FROM Produto p WHERE p.quantidadeEstoque < :quantidade", Produto.class)
        .setParameter("quantidade", quantidade)
        .getResultList();
    }
    
}
